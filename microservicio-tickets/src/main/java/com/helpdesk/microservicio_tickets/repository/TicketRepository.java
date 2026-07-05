package com.helpdesk.microservicio_tickets.repository;

import com.helpdesk.microservicio_tickets.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}