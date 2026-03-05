package com.scuola.agendamedico.controller;

import com.scuola.agendamedico.model.Prenotazione;
import com.scuola.agendamedico.model.Slot;
import com.scuola.agendamedico.repository.PrenotazioneRepository;
import com.scuola.agendamedico.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class PrenotazioneController {

    @Autowired
    private PrenotazioneRepository prenotazioneRepo;

    @Autowired
    private SlotRepository slotRepo;

    // -----------------------------------------------
    // POST /prenotazioni
    // Body JSON: { "idPaziente": 1, "idSlot": 2, "motivo": "Visita" }
    // Crea una prenotazione solo se lo slot e' Libero
    // -----------------------------------------------
    @PostMapping("/prenotazioni")
    public synchronized ResponseEntity<?> creaPrenotazione(@RequestBody Prenotazione prenotazione) {

        // Controlla che lo slot esista
        Optional<Slot> slotOpt = slotRepo.findById(prenotazione.getIdSlot());
        if (slotOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Slot non trovato");
        }

        Slot slot = slotOpt.get();

        // Controlla che lo slot sia Libero
        if (!slot.getStato().equals("Libero")) {
            return ResponseEntity.status(409)
                .body("Slot non disponibile (stato attuale: " + slot.getStato() + ")");
        }

        // Salva la prenotazione
        Prenotazione salvata = prenotazioneRepo.save(prenotazione);

        // Aggiorna lo slot a Prenotato
        slot.setStato("Prenotato");
        slotRepo.save(slot);

        System.out.println("[LOG] Prenotazione creata: id=" + salvata.getIdPrenotazione()
            + " | paziente=" + prenotazione.getIdPaziente()
            + " | slot=" + prenotazione.getIdSlot());

        return ResponseEntity.status(201).body(salvata);
    }

    // -----------------------------------------------
    // DELETE /prenotazioni/{id}
    // Annulla la prenotazione e rimette lo slot a Libero
    // -----------------------------------------------
    @DeleteMapping("/prenotazioni/{id}")
    public ResponseEntity<?> annullaPrenotazione(@PathVariable int id) {

        Optional<Prenotazione> prenOpt = prenotazioneRepo.findById(id);
        if (prenOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Prenotazione non trovata");
        }

        Prenotazione pren = prenOpt.get();

        // Rimette lo slot a Libero
        Optional<Slot> slotOpt = slotRepo.findById(pren.getIdSlot());
        slotOpt.ifPresent(slot -> {
            slot.setStato("Libero");
            slotRepo.save(slot);
        });

        prenotazioneRepo.deleteById(id);

        System.out.println("[LOG] Prenotazione annullata: id=" + id
            + " | slot=" + pren.getIdSlot() + " tornato Libero");

        return ResponseEntity.ok("Prenotazione annullata, slot liberato");
    }
}
