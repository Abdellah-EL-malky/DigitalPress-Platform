package com.digitalpress.article.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "articles")
@Data
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    private Status status = Status.DRAFT;

    private Long authorId;

    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime publishedAt;

    public enum Status {
        DRAFT, PUBLISHED
    }
}
