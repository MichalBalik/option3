package com.example.chatty.ws;
import com.example.chatty.model.*;
import com.example.chatty.service.UserRegistry;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;
@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {
    private final UserRegistry registry;
    private final ObjectMapper mapper=new ObjectMapper();
    public ChatWebSocketHandler(UserRegistry registry){ this.registry=registry; }
    @Override
    public void afterConnectionEstablished(WebSocketSession session)throws Exception{
        String username = getUsername(session);
        if(username==null){ session.close(); return; }
        registry.register(username,new UserSession(username,session));
        ChatMessage m=new ChatMessage();
        m.setType(ChatMessage.Type.JOIN);
        m.setFrom(username);
        broadcast(m);
    }
    @Override
    protected void handleTextMessage(WebSocketSession s, TextMessage msg)throws Exception{
        ChatMessage m=mapper.readValue(msg.getPayload(),ChatMessage.class);
        m.setFrom(getUsername(s));
        if(m.getTo()!=null && !m.getTo().isEmpty()) sendTo(m.getTo(),m);
        else broadcast(m);
    }
    @Override
    public void afterConnectionClosed(WebSocketSession s, CloseStatus st)throws Exception{
        String u=getUsername(s);
        registry.unregister(u);
        ChatMessage m=new ChatMessage();
        m.setType(ChatMessage.Type.LEAVE);
        m.setFrom(u);
        broadcast(m);
    }
    private String getUsername(WebSocketSession s){
        String q=s.getUri().getQuery();
        if(q==null) return null;
        for(String p:q.split("&")){
            String[] kv=p.split("=");
            if(kv.length==2 && kv[0].equals("username")) return kv[1];
        }
        return null;
    }
    private void broadcast(ChatMessage m){
        registry.listUsers().forEach(u->sendTo(u,m));
    }
    private void sendTo(String u, ChatMessage m){
        var us=registry.find(u);
        if(us==null) return;
        try{
            us.getSession().sendMessage(new TextMessage(mapper.writeValueAsString(m)));
        }catch(Exception e){}
    }
}
