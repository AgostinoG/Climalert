package ar.edu.utn.frba.dds.dtos;

import lombok.Getter;
import lombok.Setter;

public class WeatherApiResponse {
    @Getter
    @Setter
    private Current current;

    @Getter
    @Setter
    public static class Current {
        private double temp_c;
        private int humidity;
    }
}
