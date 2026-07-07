package ar.edu.utn.frba.dds.schedulers;

import ar.edu.utn.frba.dds.services.AlertService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AlertJob {

    private final AlertService alertService;

    public AlertJob(AlertService alertService) {
        this.alertService = alertService;
    }

    @Scheduled(cron = "0 * * * * *")
    public void revisarAlertasCadaMinuto() {
        alertService.processAlerts();
    }
}
