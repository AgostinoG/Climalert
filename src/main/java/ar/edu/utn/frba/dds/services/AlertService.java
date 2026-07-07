package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.dtos.ClimaRecord;
import ar.edu.utn.frba.dds.repositories.ClimaRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@Service
public class AlertService {

    private final ClimaRecordRepository repository;
    private final JavaMailSender mailSender;

    public AlertService(ClimaRecordRepository repository, JavaMailSender mailSender) {
        this.repository = repository;
        this.mailSender = mailSender;
    }

    public void processAlerts() {
        ClimaRecord ultimoRegistro = repository.findTopByOrderByFechaRegistroDesc();

        if (ultimoRegistro != null && !ultimoRegistro.isAlertaEnviada()) {
            if (ultimoRegistro.getTemperatura() > 35 && ultimoRegistro.getHumedad() > 60) {
                enviarAlertaCorreo(ultimoRegistro);

                ultimoRegistro.setAlertaEnviada(true);
                repository.save(ultimoRegistro);
            }
        }
    }

    private void enviarAlertaCorreo(ClimaRecord record) {
        SimpleMailMessage message = new SimpleMailMessage();
        String[] destinatarios = {"admin@clima.com", "emergencias@clima.com", "meteorologia@clima.com"};
        message.setTo(destinatarios);
        message.setSubject("ALERTA METEOROLÓGICA: Condiciones críticas detectadas");
        String texto = String.format(
                "Alerta de condiciones peligrosas detectadas.\n\nTemperatura: %.1f °C\nHumedad: %d %%\nFecha: %s",
                record.getTemperatura(), record.getHumedad(), record.getFechaRegistro().toString()
        );
        message.setText(texto);
        mailSender.send(message);
        System.out.println("Alerta enviada correctamente.");
    }
}
