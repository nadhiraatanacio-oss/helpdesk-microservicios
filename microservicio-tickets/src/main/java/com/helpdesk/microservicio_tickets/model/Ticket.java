package com.helpdesk.microservicio_tickets.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String descripcion;

    private String estado; // ej: "ABIERTO", "EN_PROCESO", "CERRADO"

    private LocalDateTime fechaCreacion;

    private Long usuarioId; // referencia al usuario que creó el ticket (del microservicio-usuarios)

    private Long responsableId; // referencia al usuario asignado como responsable

    @PrePersist
    public void prePersist() {
        this.fechaCreacion = LocalDateTime.now();
        if (this.estado == null) {
            this.estado = "ABIERTO";
        }
    }
}