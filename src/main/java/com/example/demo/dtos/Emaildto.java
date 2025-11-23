package com.example.demo.dtos;

public record Emaildto(Long userId,
                       String emailTo,
                       String subject,
                       String text) {
}
