package com.example.jpa;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "articles")
public class ArticleJPA {

    @Id
    public String id;

    @Column(name = "uid", nullable = false)
    public String uid;

    @Column(nullable = false)
    public String title;

    @Column(columnDefinition = "TEXT")
    public String content;

    @Column(name = "createdAt", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    public ArticleJPA() {
        this.id = UUID.randomUUID().toString();
        this.uid = this.id;
    }

    public ArticleJPA(String title, String content) {
        this();
        this.title = title;
        this.content = content;
    }

    @PrePersist
    @PreUpdate
    private void syncUid() {
        if (this.id == null || this.id.isBlank()) {
            this.id = UUID.randomUUID().toString();
        }
        if (this.uid == null || this.uid.isBlank()) {
            this.uid = this.id;
        }
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}