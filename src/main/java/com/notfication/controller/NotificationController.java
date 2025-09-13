package com.notfication.controller;

import com.notfication.entity.OrderNotification;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NotificationController {

    @MessageMapping("/sendMessage")
    @SendTo("/topic/notifications")
    public OrderNotification sendNotification(OrderNotification message) {
        System.out.println("Order Notification: " + message.getMessage());
        return message;
    }

    @GetMapping("/")
    public String home() {
        return "notifications";
    }
}




