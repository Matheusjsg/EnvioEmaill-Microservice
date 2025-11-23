package com.example.demo.Service;


import com.example.demo.infrastructure.entities.EmailEntity;
import com.example.demo.infrastructure.enums.StatusEmail;
import com.example.demo.infrastructure.repositories.EmailRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class EmailService {

    final EmailRepository emailRepository;
    final JavaMailSender emailSender;


    public EmailService(EmailRepository emailRepository, JavaMailSender emailSender) {
        this.emailRepository = emailRepository;
        this.emailSender = emailSender;
    }

    @Value(value = "${spring.mail.username")
    private String emailFrom;


    @Transactional
    public EmailEntity sendEmail(EmailEntity email) {

        try {
            email.setSendDateEmail(LocalDateTime.now());
            email.setEmailFrom(emailFrom);

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email.getEmailTo());
            message.setSubject(email.getSubject());
            message.setText(email.getText());
            emailSender.send(message);

            email.setStausEmail(StatusEmail.SENT);
        } catch (MailException e) {
            email.setStausEmail(StatusEmail.ERROR);
        } finally {
            return emailRepository.save(email);
        }
    }


}


