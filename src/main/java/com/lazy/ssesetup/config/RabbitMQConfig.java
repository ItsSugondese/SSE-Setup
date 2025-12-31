package com.lazy.ssesetup.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue notificationQueue() {
        return new Queue(RabbitMQConstants.NOTIFICATION_QUEUE_NAME, false);
    }

    @Bean
    public Queue newsQueue() {
        return new Queue(RabbitMQConstants.NEWS_QUEUE_NAME, false);
    }

    @Bean
    public TopicExchange notificationExchange() {
        return new TopicExchange(RabbitMQConstants.NOTIFICATION_EXCHANGE);
    }

    @Bean
    public TopicExchange newsExchange() {
        return new TopicExchange(RabbitMQConstants.NEWS_EXCHANGE);
    }

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(RabbitMQConstants.NOTIFICATION_EXCHANGE);
    }

    @Bean
    public Binding notificationBinding(Queue notificationQueue, TopicExchange notificationExchange) {
        return BindingBuilder.bind(notificationQueue).to(notificationExchange).with(RabbitMQConstants.NOTIFICATION_ROUTING);
    }

    @Bean
    public Binding newsBinding(Queue newsQueue, TopicExchange newsExchange) {
        return BindingBuilder.bind(newsQueue).to(newsExchange).with(RabbitMQConstants.NEWS_ROUTING);
    }
}
