package com.example.eda;

import com.example.eda.application.EDAService;
import com.example.eda.infrastructure.KafkaProducer;
import com.example.eda.infrastructure.RabbitMQConsumer;
import com.example.eda.infrastructure.ExternalServiceClient;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

public class EDAServiceTest {

    @Test
    public void testHandleEvent() {
        KafkaProducer kafkaProducer = Mockito.mock(KafkaProducer.class);
        RabbitMQConsumer rabbitMQConsumer = Mockito.mock(RabbitMQConsumer.class);
        ExternalServiceClient externalServiceClient = Mockito.mock(ExternalServiceClient.class);

        when(kafkaProducer.sendEvent("event")).thenReturn(Mono.just("Event sent to Kafka"));
        when(externalServiceClient.callExternalService()).thenReturn(Mono.just("External service called"));

        EDAService edaService = new EDAService(kafkaProducer, rabbitMQConsumer, externalServiceClient);

        Mono<String> result = edaService.handleEvent("event");
        assertEquals("External service called", result.block());
    }
}