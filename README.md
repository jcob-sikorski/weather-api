# Weather API

A simple Spring Boot API that returns current weather for a city using the free, keyless [Open-Meteo](https://open-meteo.com/) APIs.

## Requirements

- Java 17+
- Maven 3.9+

## Run

```bash
mvn spring-boot:run
```

## Example

```bash
curl "http://localhost:8081/api/weather/current?city=Warsaw"
```

If you already have another service on port `8081`, run with a different port:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8082
```

Example response:

```json
{
  "city": "Warsaw",
  "country": "Poland",
  "latitude": 52.2298,
  "longitude": 21.0118,
  "temperatureCelsius": 22.4,
  "windSpeedKmh": 8.2,
  "weatherCode": 2,
  "condition": "Mainly clear, partly cloudy, or overcast",
  "observedAt": "2026-07-05T12:00"
}
```
