package com.ivan.chat.twoclientchat;

import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {
    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 8080);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        // send Login JSON first
        Gson gson = new Gson();
        out.println(gson.toJson(new Message("login", "Ivan", "SERVER", "", System.currentTimeMillis())));
        // start listener thread to print incoming messages
        new Thread(() -> {
            String line;
            try {
                while ((line = in.readLine()) != null) {
                    System.out.println("Received message: " + line);
                }
            }catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
        // read stdin and send messages
        while(true) {
            String text = stdin.readLine();
            if(text == null) break;
            // handle /pm or /exit as needed
            out.println(gson.toJson(new Message("msg", "Ivan", "ALL", text, System.currentTimeMillis())));
        }
        socket.close();
    }
}
