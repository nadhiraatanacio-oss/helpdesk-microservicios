package com.helpdesk.microservicio_asignaciones.controller;

import com.helpdesk.microservicio_asignaciones.model.Asignacion;
import com.helpdesk.microservicio_asignaciones.service.AsignacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/asignaciones")
@RequiredArgsConstructor
public class AsignacionController {

    private final AsignacionService asignacionService;

    @GetMapping
    public List<Asignacion> listar() {
        return asignacionService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asignacion> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(asignacionService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Asignacion> crear(@RequestBody Map<String, Long> body) {
        Asignacion asignacion = asignacionService.crear(body.get("ticketId"), body.get("responsableId"));
        return ResponseEntity.ok(asignacion);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        asignacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}