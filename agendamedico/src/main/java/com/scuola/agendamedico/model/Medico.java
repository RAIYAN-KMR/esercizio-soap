package com.scuola.agendamedico.model;

import jakarta.persistence.*;

@Entity
@Table(name = "medici")
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medico")
    private int idMedico;

    @Column(name = "nome")
    private String nome;

    @Column(name = "specializzazione")
    private String specializzazione;

    public int getIdMedico() { return idMedico; }
    public void setIdMedico(int idMedico) { this.idMedico = idMedico; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSpecializzazione() { return specializzazione; }
    public void setSpecializzazione(String specializzazione) { this.specializzazione = specializzazione; }
}
