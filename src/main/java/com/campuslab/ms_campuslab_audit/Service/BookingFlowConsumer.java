package com.campuslab.ms_campuslab_audit.Service;

import java.util.concurrent.atomic.AtomicLong;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Auditoría del flujo de reservas. Grupo propio (audit-kafka): lleva su offset independiente de report-live.
 * concurrency=3: con 3 particiones, Kafka reparte una partición a cada hilo (balanceo del grupo).
 */
@Component
public class BookingFlowConsumer {

    private static final Logger log = LoggerFactory.getLogger(BookingFlowConsumer.class);
    private final AtomicLong processed = new AtomicLong();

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
