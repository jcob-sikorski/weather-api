package com.example.weatherapi.weather;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
class WeatherService {

    private final RestClient geocodingClient;
    private final RestClient forecastClient;

    WeatherService(RestClient.Builder restClientBuilder, WeatherApiProperties properties) {
        this.geocodingClient = restClientBuilder.baseUrl(properties.geocodingBaseUrl()).build();
        this.forecastClient = restClientBuilder.baseUrl(properties.forecastBaseUrl()).build();
    }

    CurrentWeatherResponse getCurrentWeather(String city) {
        GeocodingResponse geocoding = geocodingClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search")
                        .queryParam("name", city)
                        .queryParam("count", 1)
                        .queryParam("language", "en")
                        .queryParam("format", "json")
                        .build())
                .retrieve()
                .body(GeocodingResponse.class);

        Location location = firstLocation(city, geocoding);

        ForecastResponse forecast = forecastClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/forecast")
                        .queryParam("latitude", location.latitude())
                        .queryParam("longitude", location.longitude())
                        .queryParam("current_weather", true)
                        .build())
                .retrieve()
                .body(ForecastResponse.class);

        if (forecast == null || forecast.currentWeather() == null) {
            throw new WeatherNotFoundException("Current weather is unavailable for " + city);
        }

        CurrentWeather weather = forecast.currentWeather();
        return new CurrentWeatherResponse(
                location.name(),
                location.country(),
                location.latitude(),
                location.longitude(),
                weather.temperature(),
                weather.windspeed(),
                weather.weathercode(),
                WeatherCondition.describe(weather.weathercode()),
                weather.time()
        );
    }

    private Location firstLocation(String city, GeocodingResponse geocoding) {
        if (geocoding == null || geocoding.results() == null || geocoding.results().isEmpty()) {
            throw new WeatherNotFoundException("Could not find a location for " + city);
        }
        return geocoding.results().get(0);
    }

    private record GeocodingResponse(List<Location> results) {
    }

    private record Location(
            String name,
            double latitude,
            double longitude,
            String country
    ) {
    }

    private record ForecastResponse(@JsonProperty("current_weather") CurrentWeather currentWeather) {
    }

    private record CurrentWeather(
            String time,
            double temperature,
            double windspeed,
            int weathercode
    ) {
    }
}
