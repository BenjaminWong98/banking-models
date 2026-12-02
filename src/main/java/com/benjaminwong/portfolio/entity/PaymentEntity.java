package com.benjaminwong.portfolio.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("payments")
public record PaymentEntity(
        @Id Long id,
        String transactionId,
        String userId,
        BigDecimal amount,
        String status,
        LocalDateTime createdAt
) { }