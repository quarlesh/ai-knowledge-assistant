package org.example.aiassistant.controller;

import org.example.aiassistant.model.QueryRequest;
import org.example.aiassistant.model.QueryResponse;
import org.example.aiassistant.service.LlmService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class QueryController {

    private final LlmService llmService;

    public QueryController(LlmService llmService) {
        this.llmService = llmService;
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @PostMapping("/query")
    public QueryResponse query(@RequestBody QueryRequest request) {
        String answer = llmService.ask(request.getQuery());
        return new QueryResponse(answer);
    }
}