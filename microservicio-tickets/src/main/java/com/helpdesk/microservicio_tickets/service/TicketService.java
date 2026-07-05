package com.helpdesk.microservicio_tickets.service;

import com.helpdesk.microservicio_tickets.model.Ticket;
import com.helpdesk.microservicio_tickets.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    public List<Ticket> listarTodos() {
        return ticketRepository.findAll();
    }

    public Ticket buscarPorId(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado con id: " + id));
    }

    public Ticket crear(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public Ticket actualizarEstado(Long id, String nuevoEstado) {
        Ticket ticket = buscarPorId(id);
        ticket.setEstado(nuevoEstado);
        return ticketRepository.save(ticket);
    }

    public Ticket asignarResponsable(Long id, Long responsableId) {
        Ticket ticket = buscarPorId(id);
        ticket.setResponsableId(responsableId);
        return ticketRepository.save(ticket);
    }

    public void eliminar(Long id) {
        ticketRepository.deleteById(id);
    }
}