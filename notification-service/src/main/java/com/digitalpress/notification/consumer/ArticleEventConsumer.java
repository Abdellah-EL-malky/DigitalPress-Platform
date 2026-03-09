package com.digitalpress.notification.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ArticleEventConsumer {

    @KafkaListener(topics = "article.published", groupId = "notification-group")
    public void onArticlePublished(String message) {
        log.info("📢 [NOTIFICATION] New article published: {}", message);
        log.info("📧 Simulating email notification to all READER users...");
    }
}
