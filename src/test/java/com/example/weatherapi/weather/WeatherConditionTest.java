package com.example.weatherapi.weather;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class WeatherConditionTest {

    @Test
    void describesKnownWeatherCodes() {
        assertThat(WeatherCondition.describe(0)).isEqualTo("Clear sky");
        assertThat(WeatherCondition.describe(61)).isEqualTo("Rain");
        assertThat(WeatherCondition.describe(95)).isEqualTo("Thunderstorm");
    }

    @Test
    void describesUnknownWeatherCodes() {
        assertThat(WeatherCondition.describe(-1)).isEqualTo("Unknown");
    }
}
