package ru.continent.notificationservice.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.continent.notificationservice.mapper.NotificationMapper;
import ru.continent.notificationservice.repository.NotificationRepository;

@Slf4j
@Service
public class NotificationService {

    private NotificationRepository notificationRepository;
    private NotificationMapper notificationMapper;

    @Transactional
    public void sendNotification(){

    }

}
