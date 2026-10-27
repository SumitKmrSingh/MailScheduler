package com.ncs.mailScheduler.event;

import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
public class EmailNotificationEvent {
    private final UUID eventId;
    private final Instant occurredAt;
    private final String notificationType;

    public EmailNotificationEvent(String notificationType) {
        this.eventId = UUID.randomUUID();
        this.occurredAt = Instant.now();
        this.notificationType = notificationType;
    }
}
