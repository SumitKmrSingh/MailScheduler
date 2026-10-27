package com.ncs.mailScheduler.listener;

import com.ncs.mailScheduler.event.EmailNotificationEvent;
import com.ncs.mailScheduler.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailNotificationListener {
    private final EmailService emailService;

    public EmailNotificationListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @Async("emailTaskExecutor")
    @EventListener
    public void handleEmailNotification(
            EmailNotificationEvent event) {

        log.info(
                "Processing email event. eventId={}, type={}",
                event.getEventId(),
                event.getNotificationType()
        );

        try {
            emailService.sendScheduledEmail();

            log.info(
                    "Email event processed successfully. eventId={}",
                    event.getEventId()
            );

        } catch (Exception exception) {
            log.error(
                    "Email event processing failed. eventId={}",
                    event.getEventId(),
                    exception
            );

            // A durable retry mechanism should handle critical failures.
        }
    }


}
