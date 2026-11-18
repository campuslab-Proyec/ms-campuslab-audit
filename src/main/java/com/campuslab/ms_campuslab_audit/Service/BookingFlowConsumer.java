package com.campuslab.ms_campuslab_audit.service;

import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookingFlowConsumer {

    private static final Logger log = LoggerFactory.getLogger(BookingFlowConsumer.class);
    private final AtomicLong processed = new AtomicLong();

    @KafkaListener(topics = "campuslab.bookings.events", groupId = "auditkafka")
    public void onEvent(ConsumerRecord<String, String> record) {
        Map<String, Object> event;
        try {
            event = JsonUtil.parse(record.value());
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("El evento no es JSON válido: " + e.getMessage());
        }

        if (event.get("eventId") == null || event.get("bookingId") == null || event.get("status") == null) {
            throw new IllegalArgumentException("Al evento le falta eventId, bookingId o status");
        }

        log.info("[AUDIT-KAFKA] #{} partition={} offset={} evento={} reserva={} recurso={} estado={} estudiante={}",
                processed.incrementAndGet(), 
                record.partition(),
                record.offset(), 
                event.get("eventId"),
                event.get("bookingId"), 
                event.get("resourceId"),
                event.get("status"), 
                event.get("studentId"));
    }
}