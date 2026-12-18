package com.example.jpa.api;

import com.example.jpa.domain.Measurement;

import java.time.LocalDate;

public record MeasurementDto(Long id, Long locationId, LocalDate date, Double celsius) {

    public static MeasurementDto from(Measurement measurement) {
        return new MeasurementDto(
                measurement.getId(),
                measurement.getLocation().getId(),
                measurement.getDate(),
                measurement.getCelsius()
        );
    }
}