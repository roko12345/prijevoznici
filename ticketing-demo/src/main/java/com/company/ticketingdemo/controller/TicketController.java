package com.company.ticketingdemo.controller;

import com.company.ticketingdemo.kafka.KafkaProducer;
import com.company.ticketingdemo.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {

    private final TicketService ticketService;
    private final KafkaProducer kafkaProducer;

    public TicketController(TicketService ticketService, KafkaProducer kafkaProducer) {
        this.ticketService = ticketService;
        this.kafkaProducer = kafkaProducer;
    }

    @GetMapping
    public ResponseEntity<?> listTickets() {
        return ResponseEntity.ok(ticketService.list());
    }

    @PostMapping
    public ResponseEntity<?> createTicket() {
        var ticket = ticketService.create();
        kafkaProducer.sendTicketCreated(ticket);
        return ResponseEntity.ok(Map.of("status","CREATED","ticket", ticket));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<?> cancel(@PathVariable("id") String id) {
        var cancelled = ticketService.cancel(id);
        kafkaProducer.sendTicketCancelled(cancelled);
        return ResponseEntity.ok(Map.of("status","CANCELLED","ticket", cancelled));
    }
}