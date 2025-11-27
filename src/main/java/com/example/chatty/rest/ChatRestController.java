package com.example.chatty.rest;
import com.example.chatty.service.UserRegistry;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatRestController {
    private final UserRegistry registry;
    public ChatRestController(UserRegistry r){
        this.registry=r;
    }

    @GetMapping("/users")
    public ResponseEntity<?> users(){ return ResponseEntity.ok(registry.listUsers()); }
}
