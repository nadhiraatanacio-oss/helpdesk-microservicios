package com.helpdesk.microservicio_asignaciones.repository;

import com.helpdesk.microservicio_asignaciones.model.Asignacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AsignacionRepository extends JpaRepository<Asignacion, Long> {
}