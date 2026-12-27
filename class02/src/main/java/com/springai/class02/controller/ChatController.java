package com.springai.class02.controller;

import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.springai.class02.service.ChatService;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1/ai")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping
    public ChatResponse chat(@RequestParam(name = "query") String query) {
        return chatService.chat(query);
    }

    @GetMapping(path = "/stream",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestParam(name = "query") String query) {
        return chatService.stream(query);
    }
}
