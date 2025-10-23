package com.company.ticketingdemo.service;

import java.time.Instant;
import java.util.*;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    private final Map<String, Map<String,Object>> store = new LinkedHashMap<>();

    public List<Map<String,Object>> list() {
        return new ArrayList<>(store.values());
    }

    public Map<String,Object> create() {
        String id = UUID.randomUUID().toString();
        String correlationId = UUID.randomUUID().toString();
        MDC.put("correlationId", correlationId);

        Map<String,Object> t = new LinkedHashMap<>();
        t.put("id", id);
        t.put("status", "CREATED");
        t.put("createdAt", Instant.now().toString());
        store.put(id, t);
        return t;
    }

    public Map<String,Object> cancel(String id) {
        Map<String,Object> t = store.getOrDefault(id, new LinkedHashMap<>());
        t.put("id", id);
        t.put("status", "CANCELLED");
        t.put("cancelledAt", Instant.now().toString());
        store.put(id, t);
        return t;
    }
}