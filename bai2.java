package com.example.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiStructuredOutputController {

    private final ChatClient chatClient;

    public AiStructuredOutputController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public record BookInfo(String title, String author, int year, String genre, String summary) {}

    @GetMapping("/ai/book-info")
    public BookInfo getBookInfo(@RequestParam(value = "bookName", defaultValue = "Đắc Nhân Tâm") String bookName) {
        return chatClient.prompt()
                .user("Hãy cung cấp thông tin chi tiết về cuốn sách: " + bookName)
                .call()
                .entity(BookInfo.class);
    }
}