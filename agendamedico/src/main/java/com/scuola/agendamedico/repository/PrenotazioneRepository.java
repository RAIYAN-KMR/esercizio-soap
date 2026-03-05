package com.scuola.agendamedico.repository;

import com.scuola.agendamedico.model.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Integer> {

    List<Prenotazione> findByIdPaziente(int idPaziente);
}
