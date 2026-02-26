package com.example.chatapp.repository;

import com.example.chatapp.model.MessageModel;
import com.example.chatapp.model.UserModel;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class MyMessageRepository implements MessageRepository {
    private final List<MessageModel> messages = new ArrayList<>();
    private final UserRepository userRepository;

    @Override
    public List<MessageModel> getMessages() {
        return messages;
    }

    @Override
    public boolean sendMessage(UUID userId, String message) {
        UserModel userModel = userRepository.getUserByID(userId);
        if(userRepository.getUserByID(userId) == null){return false;}
        MessageModel messageModel = new MessageModel(UUID.randomUUID(), userModel, message);
        messages.add(messageModel);
        return true;
    }

    @Override
    public boolean deleteMessage(UUID userId, UUID messageID) {
        UserModel userModel = userRepository.getUserByID(userId);
        if(userModel == null){return false;}
        MessageModel messageModel = getMessage(messageID);
        if(messageModel == null){return false;}
        messages.remove(messageModel);
        return true;
    }

    @Override
    public MessageModel getMessage(UUID messageID) {
        for(MessageModel messageModel : messages){
            if(messageModel.getMessageID().equals(messageID)){
                return messageModel;
            }
        }
        return null;
    }
}
