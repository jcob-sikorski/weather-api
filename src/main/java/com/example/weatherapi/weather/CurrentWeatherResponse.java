package com.example.weatherapi.weather;

public record CurrentWeatherResponse(
        String city,
        String country,
        double latitude,
        double longitude,
        double temperatureCelsius,
        double windSpeedKmh,
        int weatherCode,
        String condition,
        String observedAt
) {
}
