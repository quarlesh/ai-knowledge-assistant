package org.example.aiassistant.service;

import org.example.aiassistant.model.OpenAIResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class LlmService {

    private final WebClient webClient;

    public LlmService() {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.openai.com/v1/responses")
                .defaultHeader("Authorization", "Bearer " + System.getenv("OPENAI_API_KEY"))
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    public String ask(String prompt) {
        String body = """
        {
          "model": "gpt-4o-mini",
          "input": "%s"
        }
        """.formatted(prompt);

        OpenAIResponse response = webClient.post()
                .bodyValue(body)
                .retrieve()
                .bodyToMono(OpenAIResponse.class)
                .block();

        return extractText(response);
    }

    private String extractText(OpenAIResponse response) {
        if (response == null || response.getOutput() == null) {
            return "No response";
        }

        return response.getOutput().stream()
                .flatMap(o -> o.getContent().stream())
                .map(OpenAIResponse.Content::getText)
                .findFirst()
                .orElse("No content");
    }
}