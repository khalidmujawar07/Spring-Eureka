package com.microservices.notification_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notification")
public class NotifiactionController {

    @GetMapping("/{notificationId}")
    public Notifications getNotifications(@PathVariable("notificationId") String notificationId){

        Notifications notificationsOne = new Notifications(notificationId, "Notification Details"+ notificationId);
        return notificationsOne;
    }
}
