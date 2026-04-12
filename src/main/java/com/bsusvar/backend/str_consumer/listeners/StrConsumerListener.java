package com.bsusvar.backend.str_consumer.listeners;

import com.bsusvar.backend.str_consumer.model.KafkaMessageEntity;
import com.bsusvar.backend.str_consumer.repository.KafkaMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Log4j2
@Component
@RequiredArgsConstructor
public class StrConsumerListener {

    private final KafkaMessageRepository kafkaMessageRepository;

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"0"}), // Listener 1 will receive messages from partition 0 in group-1
            containerFactory = "validMessageContainerFactory")
    public void listener1(String message) {
        log.info("LISTENER 1 ::: Recibiendo un mensaje: {}", message);
        kafkaMessageRepository.save(new KafkaMessageEntity(null, message, "listener1", LocalDateTime.now()));
    }

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"1"}), // Listener 2 will receive messages from partition 1 in group-1
            containerFactory = "validMessageContainerFactory")
    public void listener2(String message) {
        log.info("LISTENER 2 ::: Recibiendo un mensaje: {}", message);
        kafkaMessageRepository.save(new KafkaMessageEntity(null, message, "listener2", LocalDateTime.now()));
    }

    @KafkaListener(groupId = "group-2", topics = "str-topic", containerFactory = "validMessageContainerFactory")
    // This listener will receive all messages regardless of the partition IF the group is different from the one used by the other listeners
    public void listener3(String message) {
        log.info("LISTENER 3 ::: Recibiendo un mensaje: {}", message);
        kafkaMessageRepository.save(new KafkaMessageEntity(null, message, "listener3", LocalDateTime.now()));
    }

}
