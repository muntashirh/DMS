package com.example.DMS.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;
    private String tradeId;
    private String accountId;
    private String notificationStatus;
    private String notificationType;
    private LocalDateTime createdAt;
    private LocalDateTime processedAt;

    public Notification(){

    }

    public Notification(String tradeId, String accountId, String notificationStatus, String notificationType, LocalDateTime createdAt, LocalDateTime processedAt) {
        this.tradeId = tradeId;
        this.accountId = accountId;
        this.notificationStatus = notificationStatus;
        this.notificationType = notificationType;
        this.createdAt = createdAt;
        this.processedAt = processedAt;
    }

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public String getTradeId() {
        return tradeId;
    }

    public void setTradeId(String tradeId) {
        this.tradeId = tradeId;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getNotificationStatus() {
        return notificationStatus;
    }

    public void setNotificationStatus(String notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(LocalDateTime processedAt) {
        this.processedAt = processedAt;
    }
}
