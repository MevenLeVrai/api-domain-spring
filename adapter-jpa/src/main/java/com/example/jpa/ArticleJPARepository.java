package com.example.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleJPARepository extends JpaRepository<ArticleJPA, String> {
    ArticleJPA findByTitle(String title);

}