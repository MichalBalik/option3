package com.example.chatty.model;
import org.springframework.web.socket.WebSocketSession;
public class UserSession {
    private final String username;
    private final WebSocketSession session;
    public UserSession(String username, WebSocketSession session){
        this.username=username; this.session=session;
    }
    public String getUsername(){
        return username;
    }
    public WebSocketSession getSession(){
        return session;
    }
}
