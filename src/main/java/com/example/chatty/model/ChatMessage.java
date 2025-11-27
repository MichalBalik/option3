package com.example.chatty.model;


public class ChatMessage {
    public enum Type {JOIN, LEAVE, MESSAGE}
    private Type type;
    private String from;
    private String to;
    private String content;
    public Type getType(){return type;}
    public void setType(Type type){this.type=type;}
    public String getFrom(){return from;}
    public void setFrom(String from){this.from=from;}
    public String getTo(){return to;}
    public void setTo(String to){this.to=to;}
    public String getContent(){return content;}
    public void setContent(String content){this.content = content;}
}
