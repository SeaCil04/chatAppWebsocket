package com.example.chatapp.controller;

import com.example.chatapp.dto.CreateMessage;
import com.example.chatapp.repository.MessageRepository;
import com.example.chatapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class WebSocketController {
    private final MessageRepository messageRepository;
    private final SimpMessageSendingOperations messagingTemplate;
    @MessageMapping("/chat/message")
    public void sendMessage(@Payload CreateMessage createMessage, Principal principal) {
        boolean isOperationSuccess =  messageRepository.sendMessage(createMessage.getUserID(),createMessage.getMessage());
        if(isOperationSuccess) messagingTemplate.convertAndSend("/topic/messages",messageRepository.getMessages());
        else{
            messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/errors","Fail to send Message");
        }
    }
}
