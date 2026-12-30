package az.demo.bts;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Measurement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Station station;

    private double rssiDbm;
    private double sinrDb;
    private double temperatureC;
    private Instant measuredAt;

    protected Measurement() {}

    public Measurement(Station station, double rssiDbm, double sinrDb, double temperatureC) {
        this.station = station;
        this.rssiDbm = rssiDbm;
        this.sinrDb = sinrDb;
        this.temperatureC = temperatureC;
        this.measuredAt = Instant.now();
    }

    public Long getId() { return id; }
    public double getRssiDbm() { return rssiDbm; }
    public double getSinrDb() { return sinrDb; }
    public double getTemperatureC() { return temperatureC; }
    public Instant getMeasuredAt() { return measuredAt; }
}
