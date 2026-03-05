package com.scuola.agendamedico.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "slot")
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_slot")
    private int idSlot;

    @Column(name = "id_medico")
    private int idMedico;

    @Column(name = "dataora_inizio")
    private LocalDateTime dataOraInizio;

    @Column(name = "dataora_fine")
    private LocalDateTime dataOraFine;

    @Column(name = "stato")
    private String stato; // "Libero" / "Prenotato"

    public int getIdSlot() { return idSlot; }
    public void setIdSlot(int idSlot) { this.idSlot = idSlot; }

    public int getIdMedico() { return idMedico; }
    public void setIdMedico(int idMedico) { this.idMedico = idMedico; }

    public LocalDateTime getDataOraInizio() { return dataOraInizio; }
    public void setDataOraInizio(LocalDateTime dataOraInizio) { this.dataOraInizio = dataOraInizio; }

    public LocalDateTime getDataOraFine() { return dataOraFine; }
    public void setDataOraFine(LocalDateTime dataOraFine) { this.dataOraFine = dataOraFine; }

    public String getStato() { return stato; }
    public void setStato(String stato) { this.stato = stato; }
}
