package ru.continent.notificationservice.mapper;

import org.springframework.stereotype.Component;
import ru.continent.notificationservice.dto.NotificationDto;
import ru.continent.notificationservice.entity.Notification;


@Component
public class NotificationMapper {

    public NotificationDto toDto(Notification notification){
        NotificationDto notificationDto = new NotificationDto();
        notificationDto.setId(notification.getId());
        notificationDto.setNotificationType(notification.getNotificationType());
        notificationDto.setNotificationStatus(notification.getNotificationStatus());
        notificationDto.setPayload(notification.getPayload());
        notificationDto.setRecipient(notification.getRecipient());
        return notificationDto;
    }

    public Notification toEntity(NotificationDto notificationDto) {
        Notification notification = new Notification();
        notification.setId(notificationDto.getId());
        notification.setNotificationType(notificationDto.getNotificationType());
        notification.setNotificationStatus(notificationDto.getNotificationStatus());
        notification.setPayload(notificationDto.getPayload());
        notification.setRecipient(notificationDto.getRecipient());
        return notification;
    }

}
