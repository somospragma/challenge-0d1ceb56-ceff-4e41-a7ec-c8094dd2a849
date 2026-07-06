package com.example.eda.infrastructure;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQConsumer {
    @RabbitListener(queues = "eda-queue")
    public void receiveEvent(String event) {
        System.out.println("Received event from RabbitMQ: " + event);
    }
}