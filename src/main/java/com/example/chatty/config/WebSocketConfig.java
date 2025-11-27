package com.example.chatty.config;
import com.example.chatty.ws.ChatWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {
    public static final String CHAT_ENDPOINT = "/ws/chat";

    private final ChatWebSocketHandler chatHandler;
    public WebSocketConfig(ChatWebSocketHandler chatHandler){
        this.chatHandler = chatHandler;
    }
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry){
        registry
                .addHandler(chatHandler, CHAT_ENDPOINT)
                .setAllowedOrigins("*");
    }
}
