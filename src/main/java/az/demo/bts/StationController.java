package az.demo.bts;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/stations")
public class StationController {
    private final StationRepository stations;
    private final MeasurementRepository measurements;

    public StationController(StationRepository stations, MeasurementRepository measurements) {
        this.stations = stations;
        this.measurements = measurements;
    }

    public record MeasurementRequest(
            @NotNull @DecimalMin("-150") @DecimalMax("0") Double rssiDbm,
            @NotNull Double sinrDb,
            @NotNull Double temperatureC) {}

    @GetMapping
    public List<Station> all() { return stations.findAll(); }

    @GetMapping("/{id}")
    public Station one(@PathVariable Long id) { return find(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Station create(@Valid @RequestBody Station station) {
        station.setId(null);
        return stations.save(station);
    }

    @PutMapping("/{id}")
    public Station update(@PathVariable Long id, @Valid @RequestBody Station station) {
        find(id);
        station.setId(id);
        return stations.save(station);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void delete(@PathVariable Long id) {
        Station station = find(id);
        measurements.deleteByStationId(id);
        stations.delete(station);
    }

    @PostMapping("/{id}/measurements")
    @ResponseStatus(HttpStatus.CREATED)
    public Measurement addMeasurement(@PathVariable Long id, @Valid @RequestBody MeasurementRequest r) {
        return measurements.save(new Measurement(find(id), r.rssiDbm(), r.sinrDb(), r.temperatureC()));
    }

    @GetMapping("/{id}/measurements")
    public List<Measurement> lastMeasurements(@PathVariable Long id) {
        find(id);
        return measurements.findTop100ByStationIdOrderByMeasuredAtDesc(id);
    }

    private Station find(Long id) {
        return stations.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Stansiya tapılmadı"));
    }
}
