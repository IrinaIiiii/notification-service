package ru.continent.notificationservice.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import ru.continent.notificationservice.enums.NotificationStatus;
import ru.continent.notificationservice.enums.NotificationType;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class NotificationDto {

    private UUID id;
    private NotificationType notificationType;
    private NotificationStatus notificationStatus;
    private String recipient;
    private String payload;

}
