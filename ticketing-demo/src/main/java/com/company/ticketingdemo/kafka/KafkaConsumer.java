package com.company.ticketingdemo.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class KafkaConsumer {
    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "tickets", groupId = "ticketing-demo-group")
    public void onMessage(Map<String,Object> message) {
        log.info("Consumed message from 'tickets': {}", message);
    }
}