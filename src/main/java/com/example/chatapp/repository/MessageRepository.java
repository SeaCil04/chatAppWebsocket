package com.example.chatapp.repository;


import com.example.chatapp.model.MessageModel;

import java.util.List;
import java.util.UUID;

public interface MessageRepository {
    List<MessageModel> getMessages();
    boolean sendMessage(UUID userId, String message);
    boolean deleteMessage(UUID userId,UUID messageID);

    MessageModel getMessage(UUID messageId);
}
