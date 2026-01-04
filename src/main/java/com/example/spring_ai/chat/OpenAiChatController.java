package com.example.spring_ai.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class OpenAiChatController {

    private final ChatClient chatClient;

    public OpenAiChatController(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    // blocking call
    @GetMapping("/v1/chat")
    public String chat(){
        return chatClient
                .prompt()
                .user("Tell me interesting facts about Java but only one!!!")
                .call()
                .content();

    }
    // non-blocking call
    @GetMapping( value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(){
        return chatClient
                .prompt()
                .user("Tell me 10 best places to visit when i go to Goa this december")
                .stream()
                .content();
    }
    // ChatResponse
    @GetMapping("/joke")
    public ChatResponse joke(){
        return chatClient
                .prompt()
                .user("Tell me a funny joke ")
                .call()
                .chatResponse();
    }
}
