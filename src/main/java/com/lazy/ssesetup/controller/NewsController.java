package com.lazy.ssesetup.controller;

import com.lazy.ssesetup.services.NewsService;
import com.lazy.ssesetup.services.RabbitMQConsumer;
import com.lazy.ssesetup.services.SseBroadcastService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class NewsController {
    private final SseBroadcastService sseBroadcastService;
    private final NewsService newsService;

    public NewsController(SseBroadcastService sseBroadcastService, NewsService newsService) {
        this.sseBroadcastService = sseBroadcastService;
        this.newsService = newsService;
    }

    @GetMapping("/news")
    public SseEmitter subscribe() {
        return sseBroadcastService.subscribe();
    }

    @GetMapping("/{title}/{content}")
    public void addEvent(@PathVariable String title, @PathVariable String content) {
        newsService.addNewsItem(title, content);
    }
}
