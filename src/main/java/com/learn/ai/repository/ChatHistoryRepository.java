package com.learn.ai.repository;

import java.util.List;

public interface ChatHistoryRepository {
    // 保存会话历史记录的方法
    void saveHistory(String type, String chatId);

    // 查询会话ID列表的方法
    List<String> getChatIds(String type);
}
