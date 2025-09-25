package com.ivan.chat.twoclientchat;

import java.util.Map;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

public class TestJSON {
        public static void main(String[] args) {
            Gson gson = new Gson();

            // Create a chat message as a Map
            Map<String, String> message = new HashMap<>();
            message.put("type", "chat");
            message.put("sender", "Alice");
            message.put("content", "Hello Bob!");

            // Convert Java object → JSON string
            String jsonMessage = gson.toJson(message);
            System.out.println("JSON Message: " + jsonMessage);

            // Convert JSON string → Java object
            Map parsedMessage = gson.fromJson(jsonMessage, Map.class);
            System.out.println("Parsed Message: " + parsedMessage);
        }
}
