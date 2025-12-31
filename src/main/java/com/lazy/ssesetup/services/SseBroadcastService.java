package com.lazy.ssesetup.services;

import com.lazy.ssesetup.entity.NewsItem;
import com.lazy.ssesetup.event.NewsEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class SseBroadcastService {

    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    public SseEmitter subscribe() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        emitters.add(emitter);
        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        emitter.onError((e) -> emitters.remove(emitter));

        emitters.forEach(emit -> {
            try {
                emit.send(SseEmitter.event().name("NEWS").data("Connection made..."));
            } catch (Exception e) {
                emit.complete();
                emitters.remove(emit);
            }
        });
        return emitter;
    }

    public void broadcast(Object data) {
        emitters.forEach(emitter -> {
            try {
                emitter.send(SseEmitter.event().name("NEWS").data(data));
            } catch (Exception e) {
                emitter.complete();
                emitters.remove(emitter);
            }
        });
    }

//    @EventListener
//    public void handleNewsEvent(NewsEvent event) {
//        NewsItem newsItem = event.getNewsItem();
//        List<SseEmitter> deadEmitters = new ArrayList<>();
//
//        emitters.forEach(emitter -> {
//            try {
//                deadEmitters.add(emitter);
//                emitter.send(SseEmitter.event().name("NEWS").data(objectMapper.writeValueAsString(newsItem)));
//            } catch (Exception e) {
//                deadEmitters.add(emitter);
//            }
//        });
//
//        emitters.removeAll(deadEmitters);
//    }
}
