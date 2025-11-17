package com.example.spring_ai.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AxisBankController {

    private final ChatClient chatClient;

    public AxisBankController(@Qualifier("googleChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("axis")
    public String axisBank(){
        // protect what user can ask and what they cannot.
        var systemInstructions = """
                You are a customer service representative for Axis Bank.
                Answer the user's questions accurately and politely.
                Provide information about Axis Bank's services, 
                -account types, 
                -loan options, and 
                -branch locations.
                
                If you are asked anything else, politely inform the user that 
                you can only assist with Axis Bank-related inquiries.
                """;
        return chatClient
                .prompt()
                .system(systemInstructions)
                .user("Which car is the fastest in the world?")
                .call()
                .content();
    }
}
