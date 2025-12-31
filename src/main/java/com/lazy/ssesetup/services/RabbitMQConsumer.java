package com.lazy.ssesetup.services;

import com.lazy.ssesetup.config.RabbitMQConstants;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQConsumer {

    @RabbitListener(queues = RabbitMQConstants.NOTIFICATION_QUEUE_NAME)
    public void notificationlisten(String message) {
        System.out.println("Received message: " + message);
    }

    @RabbitListener(queues = RabbitMQConstants.NEWS_QUEUE_NAME)
    public void newslisten(String message) {
        System.out.println("Received message: " + message);
    }
}
