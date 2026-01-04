package com.example.spring_ai.chat.multimodal;

import org.springframework.ai.image.ImageOptions;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ImageGeneration {

    private final OpenAiImageModel openAiImageModel;

    public ImageGeneration(OpenAiImageModel openAiImageModel){
        this.openAiImageModel = openAiImageModel;
    }

    // needs work: not working
    @GetMapping("/generate-image")
    public ResponseEntity<Map<String, String>> generateImage(
            @RequestParam(defaultValue = "A beautiful beach.")
            String userPrompt) {
        ImageOptions options = OpenAiImageOptions.builder()
                .model("imagen-3.0-generate-002")
                .width(1024)
                .height(1024)
                .quality("hd")
                .style("vivid")
                .responseFormat("b64_json")
                .build();
        ImagePrompt imagePrompt = new ImagePrompt(userPrompt, options);
        ImageResponse imageResponse = openAiImageModel.call(imagePrompt);

        String  imageUrl = imageResponse.getResult().getOutput().getB64Json();

        return ResponseEntity.ok(Map.of(
                "prompt", userPrompt,
                "imageUrl", imageUrl
        ));
    }
}
