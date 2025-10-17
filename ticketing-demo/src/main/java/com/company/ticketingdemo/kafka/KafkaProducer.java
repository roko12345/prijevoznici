package com.company.ticketingdemo.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class KafkaProducer {
    private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);
    private final KafkaTemplate<String, Object> template;

    public KafkaProducer(KafkaTemplate<String, Object> template) {
        this.template = template;
    }

    public void sendTicketCreated(Map<String,Object> ticket) {
        log.info("Producing TicketCreated event: {}", ticket);
        template.send("tickets", Map.of(
                "eventType","TicketCreated",
                "ticket", ticket
        ));
    }

    public void sendTicketCancelled(Map<String,Object> ticket) {
        log.info("Producing TicketCancelled event: {}", ticket);
        template.send("tickets", Map.of(
                "eventType","TicketCancelled",
                "ticket", ticket
        ));
    }
}