package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.clients.WeatherApiClient;
import ar.edu.utn.frba.dds.dtos.ClimaRecord;
import ar.edu.utn.frba.dds.dtos.WeatherApiResponse;
import ar.edu.utn.frba.dds.repositories.ClimaRecordRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class WeatherIntegrationService {

    private final ClimaRecordRepository repository;
    private final WeatherApiClient apiClient;

    public WeatherIntegrationService(ClimaRecordRepository repository, WeatherApiClient apiClient) {
        this.repository = repository;
        this.apiClient = apiClient;
    }

    public void fetchWeatherData() {
        WeatherApiResponse response = apiClient.obtenerClimaActual();

        if (response != null && response.getCurrent() != null) {
            ClimaRecord record = new ClimaRecord();
            record.setTemperatura(response.getCurrent().getTemp_c());
            record.setHumedad(response.getCurrent().getHumidity());
            record.setFechaRegistro(LocalDateTime.now());

            repository.save(record);
            System.out.println("Datos climáticos guardados: " + record.getTemperatura() + "°C");
        }
    }
}
