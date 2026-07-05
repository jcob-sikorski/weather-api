package com.example.weatherapi.weather;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
class WeatherNotFoundException extends RuntimeException {

    WeatherNotFoundException(String message) {
        super(message);
    }
}
