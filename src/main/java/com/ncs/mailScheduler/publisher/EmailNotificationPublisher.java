package com.ncs.mailScheduler.publisher;

import com.ncs.mailScheduler.event.EmailNotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailNotificationPublisher {
    private final ApplicationEventPublisher eventPublisher;

    public EmailNotificationPublisher(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public void publishScheduledEmailEvent() {
        EmailNotificationEvent event = new EmailNotificationEvent("SCHEDULED_EMAIL");
        log.info("Publishing email event. eventId={}, type={}", event.getEventId(), event.getNotificationType());
        eventPublisher.publishEvent(event);
    }
}
