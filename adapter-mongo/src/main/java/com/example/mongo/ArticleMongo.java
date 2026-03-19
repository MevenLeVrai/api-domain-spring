package com.example.mongo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document(collection = "articles")
public class ArticleMongo {

    @Id
    public String id;

    public String title;
    public String content;

    public ArticleMongo() {
        this.id = UUID.randomUUID().toString();
    }

    public ArticleMongo(String title, String content) {
        this();
        this.title = title;
        this.content = content;
    }
}
