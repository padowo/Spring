package com.example.jpa.api;

import com.example.jpa.domain.Location;
import com.example.jpa.domain.Measurement;
import com.example.jpa.repository.LocationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "http://localhost:53660")
public class WeatherApiController {

    private static final Logger log = LoggerFactory.getLogger(WeatherApiController.class);

    private final LocationRepository locationRepository;

    public WeatherApiController(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public List<LocationDto> getLocations() {
        List<LocationDto> result = locationRepository.findAll().stream()
                .map(LocationDto::from)
                .toList();
        log.info("Pobrano liste lokalizacji: {} rekordow", result.size());
        return result;
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public LocationDto getLocation(@PathVariable("id") Long id) {
        Location location = findLocationOrThrow(id);
        log.info("Pobrano lokalizacje id={} ({}, {})", id, location.getCity(), location.getCountry());
        return LocationDto.from(location);
    }

    @GetMapping("/{id}/measurements")
    @Transactional(readOnly = true)
    public List<MeasurementDto> getMeasurements(@PathVariable("id") Long id) {
        Location location = findLocationOrThrow(id);
        List<MeasurementDto> result = location.getMeasurements().stream()
                .sorted(Comparator.comparing(Measurement::getDate,
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .map(MeasurementDto::from)
                .toList();
        log.info("Pobrano pomiary dla lokalizacji id={} ({}): {} rekordow",
                id, location.getCity(), result.size());
        return result;
    }

    private Location findLocationOrThrow(Long id) {
        if (id <= 0) {
            log.warn("Odrzucono zapytanie: niepoprawne id={}", id);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Identyfikator lokalizacji musi byc liczba dodatnia");
        }
        return locationRepository.findById(id).orElseThrow(() -> {
            log.warn("Nie znaleziono lokalizacji id={}", id);
            return new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Nie znaleziono lokalizacji o id " + id);
        });
    }
}