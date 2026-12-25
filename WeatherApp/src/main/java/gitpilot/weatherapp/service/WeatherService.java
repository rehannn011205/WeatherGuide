package gitpilot.weatherapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Service
public class WeatherService {
    private final RestClient restClient;
    private final String api_key;

    public WeatherService(RestClient restClient,@Value("${api.key}") String api_key){
        this.restClient = restClient;
        this.api_key = api_key;
    }

    public String getWeatherByCity(String city) {
        try {
            ResponseEntity<String> response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/data/2.5/weather")
                            .queryParam("q", city)
                            .queryParam("appid", api_key)
                            .queryParam("units", "metric")
                            .build())
                    .retrieve()
                    .toEntity(String.class);

            return response.getBody();
        } catch (RestClientResponseException ex) {
            // Propagate or map OpenWeatherMap 4xx/5xx responses cleanly
            throw new RuntimeException(
                    "Weather API error (" + ex.getStatusCode() + "): " + ex.getResponseBodyAsString(),
                    ex
            );
        }
    }
}
