package com.example.weatherapi.weather;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "weather.api")
public record WeatherApiProperties(
        String geocodingBaseUrl,
        String forecastBaseUrl
) {
}
