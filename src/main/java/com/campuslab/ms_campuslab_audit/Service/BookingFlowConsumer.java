package com.campuslab.ms_campuslab_audit.Service;

<<<<<<< HEAD
=======
import java.util.Map;
>>>>>>> e9f83a5865fa49043ce111e615b48365f944bfce
import java.util.concurrent.atomic.AtomicLong;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

<<<<<<< HEAD
/**
 * Auditoría del flujo de reservas. Grupo propio (audit-kafka): lleva su offset independiente de report-live.
 * concurrency=3: con 3 particiones, Kafka reparte una partición a cada hilo (balanceo del grupo).
 */
=======
>>>>>>> e9f83a5865fa49043ce111e615b48365f944bfce
@Component
public class BookingFlowConsumer {

    private static final Logger log = LoggerFactory.getLogger(BookingFlowConsumer.class);
    private final AtomicLong processed = new AtomicLong();

<<<<<<< HEAD
    @KafkaListener(topics = "campuslab.bookings.events", groupId = "audit-kafka", concurrency = "3")
    public void onEvent(ConsumerRecord<String, String> record) {
        BookingEventDto e = BookingEventDto.fromJson(record.value());
        if (e.eventId() == null) {
            throw new IllegalArgumentException("Al evento le falta eventId");
        }
        log.info("[AUDIT-KAFKA] #{} thread={} partition={} offset={} evento={} reserva={} recurso={} estado={} estudiante={}",
                processed.incrementAndGet(), Thread.currentThread().getName(), record.partition(), record.offset(),
                e.eventId(), e.bookingId(), e.resourceId(), e.status(), e.studentId());
    }
}
=======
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
>>>>>>> e9f83a5865fa49043ce111e615b48365f944bfce
