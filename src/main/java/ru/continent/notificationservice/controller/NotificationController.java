package ru.continent.notificationservice.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.continent.notificationservice.service.NotificationService;

@Slf4j
@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private NotificationService notificationService;

    @PostMapping
    public void sendNotification(){
        notificationService.sendNotification();
    }

}
