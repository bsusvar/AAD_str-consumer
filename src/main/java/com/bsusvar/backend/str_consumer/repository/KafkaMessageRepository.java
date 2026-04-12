package com.bsusvar.backend.str_consumer.repository;

import com.bsusvar.backend.str_consumer.model.KafkaMessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KafkaMessageRepository extends JpaRepository<KafkaMessageEntity, Long> {
}
