package com.example.jpa;

import com.example.domain.IDAOArticle;
import com.example.domain.bo.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class DAOArticleJPA implements IDAOArticle {

    @Autowired
    ArticleJPARepository articleRepository;

    @Override
    public Article getId(String id) {
        ArticleJPA articleJPA = articleRepository.findById(id).orElse(null);
        if (articleJPA == null) {
            return null;
        }

        Article article = new Article();
        article.id = articleJPA.id;
        article.title = articleJPA.title;
        article.content = articleJPA.content;

        return article;
    }

    @Override
    public List<Article> getAll() {
        List<ArticleJPA> articleJPAList = articleRepository.findAll();

        return articleJPAList.stream().map(articleJPA -> {
            Article article = new Article();
            article.id = articleJPA.id;
            article.title = articleJPA.title;
            article.content = articleJPA.content;
            return article;
        }).toList();
    }

    @Override
    public boolean delete(String id) {
        if (!articleRepository.existsById(id)) {
            return false;
        }
        articleRepository.deleteById(id);
        return true;
    }

    @Override
    public Article save(Article article) {
        if (article.id == null) {
            article.id = UUID.randomUUID().toString();
        }

        if (!articleRepository.existsById(article.id)) {
            if (articleRepository.findByTitle(article.title) != null) {
                return null;
            } else {
                ArticleJPA articleJPA = new ArticleJPA(article.title, article.content);
                articleJPA.id = article.id;
                articleJPA.uid = article.id;
                articleRepository.save(articleJPA);
                return article;
            }
        } else {
            ArticleJPA existingArticleWithSameTitle = articleRepository.findByTitle(article.title);
            if (existingArticleWithSameTitle != null && !existingArticleWithSameTitle.id.equals(article.id)) {
                return null;
            } else {
                ArticleJPA articleJPA = articleRepository.findById(article.id).orElse(null);
                if (articleJPA != null) {
                    articleJPA.title = article.title;
                    articleJPA.content = article.content;
                    articleRepository.save(articleJPA);
                }
                return article;
            }
        }
    }
}