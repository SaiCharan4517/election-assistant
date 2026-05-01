package com.election_assistant.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.election_assistant.service.AssistantService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class AssistantController {

    private final AssistantService service;

    public AssistantController(AssistantService service) {
        this.service = service;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return service.getResponse(message);
    }
}
