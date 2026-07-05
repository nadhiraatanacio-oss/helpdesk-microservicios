package com.helpdesk.microservicio_usuarios.repository;

import com.helpdesk.microservicio_usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}