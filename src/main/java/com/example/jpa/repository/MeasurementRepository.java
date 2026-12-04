package com.example.jpa.repository;

import com.example.jpa.domain.Location;
import com.example.jpa.domain.Measurement;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@RepositoryRestResource(collectionResourceRel = "measurements", path = "measurements")
public interface MeasurementRepository extends JpaRepository<Measurement, Long> {

    Page<Measurement> findByDateGreaterThanEqualAndLocation(
            @Param("date") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            @Param("location") Location location,
            Pageable pageable
    );
}