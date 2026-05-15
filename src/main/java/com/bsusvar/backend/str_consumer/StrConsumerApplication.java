package com.bsusvar.backend.str_consumer;

import com.bsusvar.backend.str_consumer.model.KafkaMessageEntity;
import com.bsusvar.backend.str_consumer.repository.KafkaMessageRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class StrConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(StrConsumerApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(KafkaMessageRepository repo) {
        return args -> {
            if (repo.count() == 0) {

                KafkaMessageEntity msg1 = new KafkaMessageEntity();
                msg1.setMessage("Mensaje de prueba 1");
                msg1.setReceivedAt(LocalDateTime.now());
                msg1.setSynced(false);

                KafkaMessageEntity msg2 = new KafkaMessageEntity();
                msg2.setMessage("Mensaje de prueba 2");
                msg2.setReceivedAt(LocalDateTime.now());
                msg2.setSynced(false);

                repo.save(msg1);
                repo.save(msg2);
            }
        };
    }

}
