package az.demo.bts;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "simulator.enabled", havingValue = "true")
public class Simulator {
    private static final Logger log = LoggerFactory.getLogger(Simulator.class);

    private final StationRepository stations;
    private final MeasurementRepository measurements;
    private final Map<Long, State> states = new HashMap<>();

    private record State(double rssi, double sinr, double temperature) {}

    public Simulator(StationRepository stations, MeasurementRepository measurements) {
        this.stations = stations;
        this.measurements = measurements;
    }

    @Scheduled(fixedRateString = "${simulator.interval-ms:5000}")
    public void generate() {
        List<Station> all = stations.findAll();
        for (Station station : all) {
            State old = states.getOrDefault(station.getId(), new State(-75, 15, 35));
            State next = new State(
                    drift(old.rssi(), 2, -110, -50),
                    drift(old.sinr(), 2, -5, 30),
                    drift(old.temperature(), 1, 20, 80));
            states.put(station.getId(), next);
            measurements.save(new Measurement(station, next.rssi(), next.sinr(), next.temperature()));
        }
        log.info("{} stansiya üçün ölçmə yazıldı", all.size());
    }

    // əvvəlki qiymətdən kiçik təsadüfi addım, hədlər daxilində
    private double drift(double value, double step, double min, double max) {
        double next = value + ThreadLocalRandom.current().nextDouble(-step, step);
        return Math.round(Math.clamp(next, min, max) * 10) / 10.0;
    }
}
