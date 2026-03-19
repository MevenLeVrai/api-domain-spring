package com.example.domain;

import com.example.domain.bo.Article;

import java.util.List;

public interface IDAOArticle {

    Article getId(String id);
    List<Article> getAll();
    boolean delete(String id);
    Article save(Article article);
}