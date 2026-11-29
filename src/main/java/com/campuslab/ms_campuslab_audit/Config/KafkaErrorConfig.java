package com.campuslab.ms_campuslab_audit.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

<<<<<<< HEAD
/** Reintenta 2 veces con 1 s de espera; si sigue fallando (o el error es permanente) publica en <topic>.DLT. */
=======
>>>>>>> e9f83a5865fa49043ce111e615b48365f944bfce
@Configuration
public class KafkaErrorConfig {

    @Bean
    public DefaultErrorHandler kafkaErrorHandler(KafkaTemplate<String, String> template) {
        DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(template);
        DefaultErrorHandler handler = new DefaultErrorHandler(recoverer, new FixedBackOff(1000L, 2L));
        handler.addNotRetryableExceptions(IllegalArgumentException.class);
        return handler;
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> e9f83a5865fa49043ce111e615b48365f944bfce
