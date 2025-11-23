package com.example.demo.infrastructure.repositories;

import com.example.demo.infrastructure.entities.EmailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepository extends JpaRepository<EmailEntity, Long> {
}
