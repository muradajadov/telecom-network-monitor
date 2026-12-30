package az.demo.bts;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeasurementRepository extends JpaRepository<Measurement, Long> {
    List<Measurement> findTop100ByStationIdOrderByMeasuredAtDesc(Long stationId);
    void deleteByStationId(Long stationId);
}
