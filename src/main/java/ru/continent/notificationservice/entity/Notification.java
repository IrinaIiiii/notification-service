package ru.continent.notificationservice.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import ru.continent.notificationservice.enums.NotificationStatus;
import ru.continent.notificationservice.enums.NotificationType;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "notifications")
@Builder
public class Notification{

//    id: UUID
//    type: EMAIL | WEBHOOK
//    recipient: String
//    payload: JSON
//    status: NEW | SENT | FAILED
//    createdAt: Instant
//    API
//    POST /notifications — отправка уведомления

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private UUID id;

    @Column(name = "notificationType", nullable=false)
    private NotificationType notificationType;

    @Column(name = "notificationStatus", nullable=false)
    private NotificationStatus notificationStatus;

    @Column(name = "recipient", nullable=false)
    private String recipient;

    @Column(name = "payload")
    private String payload;

    @CreationTimestamp
    @Column(name = "createdAt", nullable=false)
    private LocalDateTime createdAt;

}
