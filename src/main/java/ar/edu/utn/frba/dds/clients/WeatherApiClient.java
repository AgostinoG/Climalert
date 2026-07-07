package ar.edu.utn.frba.dds.clients;

import ar.edu.utn.frba.dds.dtos.WeatherApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherApiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.location}")
    private String location;

    public WeatherApiResponse obtenerClimaActual() {
        String url = String.format("%s?key=%s&q=%s", apiUrl, apiKey, location);
        return restTemplate.getForObject(url, WeatherApiResponse.class);
    }
}
