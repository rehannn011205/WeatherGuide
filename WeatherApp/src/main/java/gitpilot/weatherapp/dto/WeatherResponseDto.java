package gitpilot.weatherapp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record WeatherResponseDto(
            String name,
            MainMetrics main,
            List<Condition> weather) {
    public record MainMetrics(
            double temp,
            @JsonProperty("feels_like") double feelsLike,
            int humidity) {
    }

    public record Condition(String main, String description) {
    }
}


