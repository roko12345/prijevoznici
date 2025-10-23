package com.company.ticketingdemo.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class KafkaProducer {
    private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);
    private final KafkaTemplate<String, Object> template;
    private final ObjectMapper objectMapper;

    public KafkaProducer(KafkaTemplate<String, Object> template, ObjectMapper objectMapper) {
        this.template = template;
        this.objectMapper = objectMapper;
    }

    public void sendTicketCreated(Map<String,Object> ticket) {
        sendEvent("TicketCreated", ticket);
    }

    public void sendTicketCancelled(Map<String,Object> ticket) {
        sendEvent("TicketCancelled", ticket);
    }

    private void sendEvent(String eventType, Map<String,Object> ticket) {
        try {
            String json = objectMapper.writeValueAsString(Map.of(
                    "eventType", eventType,
                    "ticket", ticket
            ));
            log.info("Producing {} event: {}", eventType, json);
            template.send("tickets", json);
        } catch (Exception e) {
            log.error("Failed to serialize event: {}", e.getMessage(), e);
        }
    }
}