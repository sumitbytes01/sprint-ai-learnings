package com.example.spring_ai.chat.multimodal;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;

@RestController
public class ImageDetection {

    @Value("classpath:/images/image.jpg")
    Resource imagePath;

    private final ChatClient chatClient;

    public ImageDetection(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("image-to-text")
    public String getImageDetails() {
        return chatClient.prompt()
                .user(userPrompt ->
                {
                    userPrompt.text("Could you help me find out what the image is all about.");
                    userPrompt.media(MimeTypeUtils.IMAGE_JPEG, imagePath);
                })
                .call()
                .content();
    }
}
