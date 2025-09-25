package com.ivan.chat.twoclientchat;

public class Message {
    public String type;   // "login", "msg", "command"
    public String from;   // sender username
    public String to;     // recipient username or "ALL"
    public String body;   // the actual message
    public long ts;// timestamp

    public Message() {}

    public Message(String type, String from, String to, String body, long ts) {
        this.type=type;this.from=from;this.to=to;this.body=body;this.ts=ts;
    }
}
