package com.bsusvar.backend.str_consumer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "kafka_messages")
public class KafkaMessageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String message;

    @Column(name = "listener_id", nullable = false)
    private String listenerId;

    @Column(name = "received_at")
    private LocalDateTime receivedAt;

    @Column(name = "synced")
    private Boolean synced;

    @Column(name = "synced_at")
    private LocalDateTime syncedAt;
}
