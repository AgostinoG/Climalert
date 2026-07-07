package ar.edu.utn.frba.dds.schedulers;

import ar.edu.utn.frba.dds.services.WeatherIntegrationService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaJob {

    private final WeatherIntegrationService climaService;

    public ClimaJob(WeatherIntegrationService climaService) {
        this.climaService = climaService;
    }

    @Scheduled(cron = "0 */5 * * * *")
    public void obtenerClimaCada5Minutos() {
        climaService.fetchWeatherData();
    }
}
