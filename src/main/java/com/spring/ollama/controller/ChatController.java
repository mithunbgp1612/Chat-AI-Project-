package com.spring.ollama.controller;

import com.spring.ollama.service.ChatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    ChatService chatService;

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q") String message)
    {
        return ResponseEntity.ok(chatService.chat(message));
    }
}
