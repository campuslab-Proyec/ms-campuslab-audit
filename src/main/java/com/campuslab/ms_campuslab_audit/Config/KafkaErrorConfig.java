package com.campuslab.ms_campuslab_audit.Config;

import org.apache.kafka.common.TopicPartition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.ExponentialBackOff;

/**
 * Reintentos con backoff exponencial (1 s, 2 s, 4 s) y, si sigue fallando
 * o el error es permanente, publica en &lt;topic&gt;.DLT.
 *
 * El backoff exponencial le da tiempo a recuperarse a una dependencia caida
 * (la base de datos, por ejemplo) en vez de golpearla cada segundo.
 */
@Configuration
public class KafkaErrorConfig {

    @Bean
    public DefaultErrorHandler kafkaErrorHandler(KafkaTemplate<String, String> template) {
        // Nombre fijo: <topic>.DLT, misma particion que el mensaje original
        DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(template,
                (record, ex) -> new TopicPartition(record.topic() + ".DLT", record.partition()));

        // 1 s, luego 2 s, luego 4 s. Al superar los 7 s acumulados deja de reintentar
        // y el mensaje se va al DLT: 3 reintentos como maximo.
        ExponentialBackOff backOff = new ExponentialBackOff(1000L, 2.0);
        backOff.setMaxInterval(4000L);
        backOff.setMaxElapsedTime(7000L);

        DefaultErrorHandler handler = new DefaultErrorHandler(recoverer, backOff);
        // Un JSON invalido no se arregla reintentando: va directo al DLT.
        handler.addNotRetryableExceptions(IllegalArgumentException.class);
        return handler;
    }
}
