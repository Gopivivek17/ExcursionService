package com.cruiseline.common.notification;

import com.cruiseline.common.enums.NotificationCategory;
import org.springframework.stereotype.Service;

/**
 * Reusable façade over the notification Feign client. Swallows failures so a
 * notification problem (or notification-service being down) never breaks the
 * business operation that triggered it — notifications are non-critical.
 */
@Service
public class NotificationGateway {

    private final NotificationClient notificationClient;

    public void notify(Long userId, String message, NotificationCategory category) {
        if (userId == null) return;
        try {
            notificationClient.send(new NotificationRequest(userId, message, category.name()));
        } catch (Exception e) {
            log.warn("Notification skipped (notification-service unavailable): {}", e.getMessage());
        }
    }

    public NotificationGateway(NotificationClient notificationClient) {
        this.notificationClient = notificationClient;
    }

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(NotificationGateway.class);
}
