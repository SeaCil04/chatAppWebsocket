package com.example.chatapp.configguration;

import com.example.chatapp.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.net.http.WebSocket;
import java.sql.SQLOutput;

@Component
@AllArgsConstructor
public class WebsocketEventListener {
    private final UserRepository userRepository;
    private final SimpMessageSendingOperations messagingTemplate;
    @EventListener
    public void onConnected(SessionConnectedEvent event)
    {
        userRepository.increaseUserCount();
        messagingTemplate.convertAndSend("/topic/user-number",userRepository.getUserCount());
    }

    @EventListener
    public void printUserEnter(SessionConnectedEvent event){
        System.out.println("New user has joined!");
        System.out.println(event.toString());
    }
    @EventListener
    public void onDisconnect(SessionDisconnectEvent event)
    {
        userRepository.decreaseUserCount();
        messagingTemplate.convertAndSend("/topic/user-number",userRepository.getUserCount());
    }
}
