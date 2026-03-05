package com.scuola.agendamedico.repository;

import com.scuola.agendamedico.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface SlotRepository extends JpaRepository<Slot, Integer> {

    List<Slot> findByIdMedicoAndDataOraInizioGreaterThanEqualAndDataOraFineLessThanEqual(
        int idMedico,
        LocalDateTime dal,
        LocalDateTime al
    );
}
