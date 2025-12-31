package com.lazy.ssesetup.event;

import com.lazy.ssesetup.entity.NewsItem;
import org.springframework.context.ApplicationEvent;

public class NewsEvent extends ApplicationEvent {
    private final NewsItem newsItem;

    public NewsEvent(Object source, NewsItem newsItem) {
        super(source);
        this.newsItem = newsItem;
    }

    public NewsItem getNewsItem() {
        return newsItem;
    }
}
