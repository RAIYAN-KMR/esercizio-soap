package com.scuola.agendamedico.repository;

import com.scuola.agendamedico.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, Integer> {
}
