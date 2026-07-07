package ar.edu.utn.frba.dds.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ClimaRecord {
    private Long id;
    private double temperatura;
    private int humedad;
    private LocalDateTime fechaRegistro;

    private boolean alertaEnviada = false;

    public boolean isAlertaEnviada() { return alertaEnviada; }
}
