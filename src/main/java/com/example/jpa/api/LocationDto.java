package com.example.jpa.api;

import com.example.jpa.domain.Location;

public record LocationDto(Long id, String city, String country, Double latitude, Double longitude) {

    public static LocationDto from(Location location) {
        return new LocationDto(
                location.getId(),
                location.getCity(),
                location.getCountry(),
                location.getLatitude(),
                location.getLongitude()
        );
    }
}