package com.example.jpa.config;

import com.example.jpa.domain.Location;
import com.example.jpa.domain.Measurement;
import com.example.jpa.repository.LocationRepository;
import com.example.jpa.repository.MeasurementRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final LocationRepository locationRepository;
    private final MeasurementRepository measurementRepository;

    public DataInitializer(LocationRepository locationRepository,
                           MeasurementRepository measurementRepository) {
        this.locationRepository = locationRepository;
        this.measurementRepository = measurementRepository;
    }

    @Override
    public void run(String... args) {
        if (locationRepository.count() > 0) {
            log.info("Baza zawiera juz dane - pomijam inicjalizacje");
            return;
        }

        Location szczecin = location("Szczecin", "PL", 53.4289, 14.553);
        Location police = location("Police", "PL", 53.5521, 14.5718);
        locationRepository.saveAll(List.of(szczecin, police));

        measurementRepository.saveAll(List.of(
                measurement(szczecin, "2026-12-18", 3.0),
                measurement(szczecin, "2026-12-19", 1.0),
                measurement(szczecin, "2026-12-20", -2.0),
                measurement(police, "2026-12-18", 2.0),
                measurement(police, "2026-12-19", 0.0)
        ));

        log.info("Zainicjalizowano baze: 2 lokalizacje, 5 pomiarow");
    }

    private Location location(String city, String country, double latitude, double longitude) {
        Location location = new Location();
        location.setCity(city);
        location.setCountry(country);
        location.setLatitude(latitude);
        location.setLongitude(longitude);
        return location;
    }

    private Measurement measurement(Location location, String date, double celsius) {
        Measurement measurement = new Measurement();
        measurement.setLocation(location);
        measurement.setDate(LocalDate.parse(date));
        measurement.setCelsius(celsius);
        return measurement;
    }
}