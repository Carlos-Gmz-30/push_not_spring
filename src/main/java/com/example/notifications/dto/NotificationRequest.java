package com.example.notifications.dto;

import java.util.Map;

import lombok.Data;

@Data
public class NotificationRequest {
    private String token;
    private String topic;
    private String title;
    private String body;
    private Map<String, String> data;
}
