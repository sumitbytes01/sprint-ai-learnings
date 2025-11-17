package com.example.spring_ai.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArticleController {
    private final ChatClient chatClient;

    public ArticleController(@Qualifier("googleChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChatClient getChatClient(@Qualifier("googleChatClient") ChatClient chatClient) {
        return chatClient;
    }

    @GetMapping("post/new")
    public String generateBlogPost(@RequestParam(value = "topic",
            defaultValue = "JDK Virtual Threads")
                                   String topic) {
        var systemInstructions = """
                Blog post generation guidelines:
                -Length & Purpose
                    The post should be approximately 500 words long.
                    The purpose is to educate a target audience on the provided topic [topic].
                -Structure
                    The post must begin with a strong introduction, followed by
                    well-organized sections with clear headings, and end with a concise conclusion.
                    Include a table of contents at the start if the post exceeds 400 words.
                -Content Requirement
                    Address the following key points:
                        include definitions, real world examples, benefits, challenges, and future outlook.
                    Ensure accuracy and depth in explanations.
                    Integrate relevant examples, data, or references where appropriate.
                -Tone & Style
                    Use a professional tone
                    Write in first person.
                    The style should be creative as best fits the target audience.
                -Response Formatting
                    Return your response as Markdown.
                    Use clear headings and subheadings.
                    Bullet points and tables may be used for clarity.
                    All sections should be well formatted and easy to read.
                    Start with the title in H1, followed by the introduction, main body, and conclusion.
                    Do not include any meta commentary; produce only the blog post as specified.
                """;
        System.out.println(topic+"=============================");
        return chatClient
                .prompt()
                .system(systemInstructions)
                .user(promptUserText ->{
                    promptUserText.text("Generate a blog post about the {topic}");
                            promptUserText.param("topic", topic);
                })
                .call()
                .content();
    }
}
