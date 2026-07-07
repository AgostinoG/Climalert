package ar.edu.utn.frba.dds.repositories;

import ar.edu.utn.frba.dds.dtos.ClimaRecord;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ClimaRecordRepository {

    private final List<ClimaRecord> registros = new ArrayList<>();
    private Long contadorId = 1L;

    public void save(ClimaRecord record) {
        if (record.getId() == null) {
            record.setId(contadorId++);
            registros.add(record);
        }
    }
    
    public ClimaRecord findTopByOrderByFechaRegistroDesc() {
        if (registros.isEmpty()) {
            return null;
        }
        return registros.get(registros.size() - 1);
    }
}
