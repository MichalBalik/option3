package com.example.chatty.service;
import com.example.chatty.model.UserSession;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@Component
public class UserRegistry {
    private final Map<String, UserSession> users=new ConcurrentHashMap<>();
    public void register(String u, UserSession s){
        users.put(u,s);
    }
    public void unregister(String u){
        users.remove(u);
    }
    public Collection<String> listUsers(){
        return users.keySet();
    }
    public UserSession find(String u){
        return users.get(u);
    }
}
