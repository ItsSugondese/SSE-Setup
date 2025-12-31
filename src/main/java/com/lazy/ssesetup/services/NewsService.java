package com.lazy.ssesetup.services;

import com.lazy.ssesetup.config.RabbitMQConstants;
import com.lazy.ssesetup.entity.NewsItem;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class NewsService {

    private final List<NewsItem> newsItems = new ArrayList<>();
    private  final SseBroadcastService sseBroadcastService;
    private final RabbitMQProducer rabbitMQProducer;
    private final ObjectMapper objectMapper = new ObjectMapper();


    @Autowired
    public NewsService(SseBroadcastService sseBroadcastService, RabbitMQProducer rabbitMQProducer) {
        this.sseBroadcastService = sseBroadcastService;
        this.rabbitMQProducer = rabbitMQProducer;
    }


    @RabbitListener(queues = RabbitMQConstants.NEWS_QUEUE_NAME)
    public void handleIncomingMessage(String msg) {
        System.out.println("🐇 Received from RabbitMQ: " + msg);

        // business logic
        // save, update, process, etc…

        // push to browser via SSE
        sseBroadcastService.broadcast(msg);
    }

    public void addNewsItem(String title, String content) {
        NewsItem newsItem = new NewsItem(title, content, LocalDateTime.now());
        newsItems.clear();
        newsItems.add(newsItem);

        rabbitMQProducer.sendNewsMessage(objectMapper.writeValueAsString(newsItem));
    }
}
