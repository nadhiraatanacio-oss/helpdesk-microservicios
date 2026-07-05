package com.helpdesk.microservicio_asignaciones.service;

import com.helpdesk.microservicio_asignaciones.model.Asignacion;
import com.helpdesk.microservicio_asignaciones.repository.AsignacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AsignacionService {

    private final AsignacionRepository asignacionRepository;
    private final UsuarioClient usuarioClient;

    public List<Asignacion> listarTodas() {
        return asignacionRepository.findAll();
    }

    public Asignacion buscarPorId(Long id) {
        return asignacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignación no encontrada con id: " + id));
    }

    public Asignacion crear(Long ticketId, Long responsableId) {
        // Llama al microservicio-usuarios para traer el nombre real del responsable
        Map usuario = usuarioClient.obtenerUsuario(responsableId);

        Asignacion asignacion = new Asignacion();
        asignacion.setTicketId(ticketId);
        asignacion.setResponsableId(responsableId);
        asignacion.setNombreResponsable(usuario != null ? (String) usuario.get("nombre") : "Desconocido");

        return asignacionRepository.save(asignacion);
    }

    public void eliminar(Long id) {
        asignacionRepository.deleteById(id);
    }
}