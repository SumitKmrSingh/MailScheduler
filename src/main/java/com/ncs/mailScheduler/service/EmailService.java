package com.ncs.mailScheduler.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private final String from;
    private final String to;
    private final String subject;
    private static int count=0;

    public EmailService(
            JavaMailSender mailSender,
            @Value("${app.mail.from}") String from,
            @Value("${app.mail.to}") String to,
            @Value("${app.mail.subject}") String subject) {

        this.mailSender = mailSender;
        this.from = from;
        this.to = to;
        this.subject = subject;
    }

    public void sendScheduledEmail() {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(from);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(buildEmailBody());

        try {
            log.info("Attempting to send scheduled email to: {}", to);
            count++;
            log.info("Value of count : "+count);
            if (count > 5){
                log.info("Calling send() method and value of count : "+count);
                mailSender.send(message);
                count=0;
                log.info("after Calling send() method value of count : "+count);
            }


            log.info("Email submitted successfully to SMTP for recipient {}", to);

        } catch (MailException exception) {
            log.error("Failed to submit email to SMTP for recipient {}", to, exception);
            throw exception;
        }
    }


    private String buildEmailBody() {
        return """
            Dear User,

            Greetings from the Email Scheduler System!

            We hope you are doing well.

            This is a friendly notification to inform you that the scheduled email job has been executed successfully. The system is running as expected, and this email confirms that the scheduled notification process is working correctly.

            Execution Details:
            Status: Successful
            Execution Time (UTC): %s

            Thank you for your time. No action is required from your side.

            Best regards,
            NCS Team
            Automated Email Notification System
            """.formatted(Instant.now());
    }

}
