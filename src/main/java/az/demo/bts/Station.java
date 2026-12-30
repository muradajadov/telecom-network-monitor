package az.demo.bts;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Station {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @DecimalMin("-90") @DecimalMax("90")
    private double latitude;

    @DecimalMin("-180") @DecimalMax("180")
    private double longitude;

    @Positive
    private double frequencyMhz;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public double getFrequencyMhz() { return frequencyMhz; }
    public void setFrequencyMhz(double frequencyMhz) { this.frequencyMhz = frequencyMhz; }
}
