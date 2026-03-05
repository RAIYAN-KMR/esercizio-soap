package com.scuola.agendamedico.controller;

import com.scuola.agendamedico.model.Medico;
import com.scuola.agendamedico.model.Slot;
import com.scuola.agendamedico.repository.MedicoRepository;
import com.scuola.agendamedico.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
public class MedicoController {

    @Autowired
    private MedicoRepository medicoRepo;

    @Autowired
    private SlotRepository slotRepo;

    // -----------------------------------------------
    // GET /medici
    // Ritorna la lista di tutti i medici
    // -----------------------------------------------
    @GetMapping("/medici")
    public List<Medico> listaMedici() {
        return medicoRepo.findAll();
    }

    // -----------------------------------------------
    // GET /medici/{id}/slot?dal=2025-01-01&al=2025-12-31
    // Ritorna gli slot di un medico in un intervallo
    // -----------------------------------------------
    @GetMapping("/medici/{id}/slot")
    public ResponseEntity<?> slotMedico(
            @PathVariable int id,
            @RequestParam String dal,
            @RequestParam String al) {

        // Valida che dal <= al
        if (dal.compareTo(al) > 0) {
            return ResponseEntity.badRequest()
                .body("Errore: 'dal' deve essere minore o uguale ad 'al'");
        }

        // Controlla che il medico esista
        if (!medicoRepo.existsById(id)) {
            return ResponseEntity.status(404).body("Medico non trovato");
        }

        LocalDateTime dalDT = LocalDate.parse(dal).atStartOfDay();
        LocalDateTime alDT  = LocalDate.parse(al).atTime(23, 59, 59);

        List<Slot> slots = slotRepo
            .findByIdMedicoAndDataOraInizioGreaterThanEqualAndDataOraFineLessThanEqual(
                id, dalDT, alDT
            );

        return ResponseEntity.ok(slots);
    }
}
