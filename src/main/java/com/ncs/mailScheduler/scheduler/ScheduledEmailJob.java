package com.ncs.mailScheduler.scheduler;

import com.ncs.mailScheduler.publisher.EmailNotificationPublisher;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Slf4j
@Component
public class ScheduledEmailJob {
    private final EmailNotificationPublisher notificationPublisher;

    public ScheduledEmailJob(
            EmailNotificationPublisher notificationPublisher) {
        this.notificationPublisher = notificationPublisher;
    }

//    @Scheduled(initialDelayString = "${app.mail.initial-delay-ms:10000}",
//            fixedDelayString = "${app.mail.interval-ms:300000}"
//    )

    @Scheduled(fixedRate = 5000)
    public void triggerEmailNotification() {
        log.info("Scheduled job triggered at {}", Instant.now());
        try {
            notificationPublisher.publishScheduledEmailEvent();
        } catch (RuntimeException exception) {
            log.error("Failed to publish email notification event", exception);
        }
    }
}
