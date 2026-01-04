package com.example.spring_ai.chat;

import com.example.spring_ai.chat.output.Itinerary;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VacationController {

    private final ChatClient chatClient;

    public VacationController(@Qualifier("openAiChatClient") ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @GetMapping("vacation/unstructured")
    public String getVacationDetails(){
        return chatClient.prompt()
                .user("Plan a trip to Goa for me!!")
                .call()
                .content();
    }

    @GetMapping("vacation/structured")
    public Itinerary getStructuredVacationDetails(){
        return chatClient.prompt()
                .user("Plan a trip to Goa for me!!")
                .call()
                .entity(Itinerary.class);
    }
}
