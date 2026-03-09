package com.digitalpress.article.service;

import com.digitalpress.article.client.UserClient;
import com.digitalpress.article.entity.Article;
import com.digitalpress.article.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final UserClient userClient;

    public Article create(Article article) {
        article.setStatus(Article.Status.DRAFT);
        article.setCreatedAt(LocalDateTime.now());
        return articleRepository.save(article);
    }

    public Page<Article> getAll(Pageable pageable) {
        return articleRepository.findAll(pageable);
    }

    public Page<Article> getPublished(Pageable pageable) {
        return articleRepository.findByStatus(Article.Status.PUBLISHED, pageable);
    }

    public Article getById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));
    }

    public Article update(Long id, Article updated) {
        Article article = getById(id);
        article.setTitle(updated.getTitle());
        article.setContent(updated.getContent());
        return articleRepository.save(article);
    }

    public Article publish(Long id) {
        Article article = getById(id);
        article.setStatus(Article.Status.PUBLISHED);
        article.setPublishedAt(LocalDateTime.now());
        articleRepository.save(article);
        // Kafka event
        kafkaTemplate.send("article.published", "Article published: " + article.getId() + " - " + article.getTitle());
        return article;
    }

    public void delete(Long id) {
        articleRepository.deleteById(id);
    }

    public Map<String, Long> getStats() {
        long total = articleRepository.count();
        long published = articleRepository.findByStatus(Article.Status.PUBLISHED, Pageable.unpaged()).getTotalElements();
        long drafts = total - published;
        return Map.of("total", total, "published", published, "drafts", drafts);
    }
}
