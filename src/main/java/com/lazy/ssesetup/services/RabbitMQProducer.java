package com.lazy.ssesetup.services;


import com.lazy.ssesetup.config.RabbitMQConfig;
import com.lazy.ssesetup.config.RabbitMQConstants;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendNotificationMessage(String message) {
        rabbitTemplate.convertAndSend(RabbitMQConstants.NOTIFICATION_EXCHANGE, RabbitMQConstants.NOTIFICATION_ROUTING, message);
    }

    public void sendNewsMessage(String message) {
        rabbitTemplate.convertAndSend(RabbitMQConstants.NEWS_EXCHANGE, RabbitMQConstants.NEWS_ROUTING, message);
    }
}
