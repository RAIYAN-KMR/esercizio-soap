package com.scuola.agendamedico.model;

import jakarta.persistence.*;

@Entity
@Table(name = "prenotazioni")
public class Prenotazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prenotazione")
    private int idPrenotazione;

    @Column(name = "id_paziente")
    private int idPaziente;

    @Column(name = "id_slot")
    private int idSlot;

    @Column(name = "motivo")
    private String motivo;

    public int getIdPrenotazione() { return idPrenotazione; }
    public void setIdPrenotazione(int idPrenotazione) { this.idPrenotazione = idPrenotazione; }

    public int getIdPaziente() { return idPaziente; }
    public void setIdPaziente(int idPaziente) { this.idPaziente = idPaziente; }

    public int getIdSlot() { return idSlot; }
    public void setIdSlot(int idSlot) { this.idSlot = idSlot; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
}
