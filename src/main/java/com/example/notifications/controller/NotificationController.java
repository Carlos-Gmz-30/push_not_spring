package com.example.notifications.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notifications.dto.NotificationRequest;
import com.example.notifications.service.FirebaseMessagingService;
import com.google.firebase.messaging.FirebaseMessagingException;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final FirebaseMessagingService firebaseService;

    public NotificationController(FirebaseMessagingService firebaseService) {
        this.firebaseService = firebaseService;
    }

    @PostMapping("/send")
    public String send(@RequestBody NotificationRequest request)
            throws FirebaseMessagingException {
        return firebaseService.sendNotification(request);
    }
}
