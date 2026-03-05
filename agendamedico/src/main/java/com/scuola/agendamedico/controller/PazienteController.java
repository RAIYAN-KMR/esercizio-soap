package com.scuola.agendamedico.controller;

import com.scuola.agendamedico.model.Prenotazione;
import com.scuola.agendamedico.repository.PrenotazioneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PazienteController {

    @Autowired
    private PrenotazioneRepository prenotazioneRepo;

    // -----------------------------------------------
    // GET /pazienti/{id}/prenotazioni
    // Ritorna tutte le prenotazioni di un paziente
    // -----------------------------------------------
    @GetMapping("/pazienti/{id}/prenotazioni")
    public List<Prenotazione> prenotazioniPaziente(@PathVariable int id) {
        return prenotazioneRepo.findByIdPaziente(id);
    }
}
