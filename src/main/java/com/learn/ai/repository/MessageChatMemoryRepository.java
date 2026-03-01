package com.learn.ai.repository;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class MessageChatMemoryRepository implements ChatHistoryRepository{
    // 在内存中保存 不同业务类型下的所有会话记录
    private final Map<String, List<String>> chatHistory = new HashMap<>();

    @Override
    public void saveHistory(String type, String chatId) {
        /*if (!chatHistory.containsKey(type)) {
            chatHistory.put(type, new ArrayList<>());
        }
        List<String> chatIds = chatHistory.get(type);*/
        List<String> chatIds = chatHistory.computeIfAbsent(type, k -> new ArrayList<>());

        if(chatIds.contains(chatId)){
            return;
        }
        chatIds.add(chatId);

    }

    @Override
    public List<String> getChatIds(String type) {
        /*List<String> chatIds = chatHistory.get(type);
        return chatIds == null ?  List.of() : chatIds;*/
        return chatHistory.getOrDefault(type, List.of());
    }
}
