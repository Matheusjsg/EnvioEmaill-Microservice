package com.example.demo.infrastructure.entities;


import com.example.demo.infrastructure.enums.StatusEmail;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name= "Emails_tb" )
public class EmailEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long emailId;
    private Long userId;



    private String emailFrom;
    private String emailTo;
    private String subject;
    @Column(columnDefinition =  "TEXT")
    private String text;


    public String getEmailFrom() {
        return emailFrom;
    }

    public void setEmailFrom(String emailFrom) {
        this.emailFrom = emailFrom;
    }
    public Long getEmailId() {
        return emailId;
    }

    public void setEmailId(Long emailId) {
        this.emailId = emailId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmailTo() {
        return emailTo;
    }

    public void setEmailTo(String emailTo) {
        this.emailTo = emailTo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getSendDateEmail() {
        return sendDateEmail;
    }

    public void setSendDateEmail(LocalDateTime sendDateEmail) {
        this.sendDateEmail = sendDateEmail;
    }

    public StatusEmail getStausEmail() {
        return stausEmail;
    }

    public void setStausEmail(StatusEmail stausEmail) {
        this.stausEmail = stausEmail;
    }

    private LocalDateTime sendDateEmail;
    private StatusEmail stausEmail;

}
