package com.example.mongo;

import com.example.domain.IDAOArticle;
import com.example.domain.bo.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class DAOArticleMongo implements IDAOArticle {

    @Autowired
    ArticleMongoRepository articleMongoRepository;

    @Override
    public Article getId(String id) {
        ArticleMongo articleMongo = articleMongoRepository.findById(id).orElse(null);
        if (articleMongo == null) {
            return null;
        }

        Article article = new Article();
        article.id = articleMongo.id;
        article.title = articleMongo.title;
        article.content = articleMongo.content;

        return article;
    }

    @Override
    public List<Article> getAll() {
        List<ArticleMongo> articleMongoList = articleMongoRepository.findAll();

        return articleMongoList.stream().map(articleMongo -> {
            Article article = new Article();
            article.id = articleMongo.id;
            article.title = articleMongo.title;
            article.content = articleMongo.content;
            return article;
        }).toList();
    }

    @Override
    public boolean delete(String id) {
        if (!articleMongoRepository.existsById(id)) {
            return false;
        }
        articleMongoRepository.deleteById(id);
        return true;
    }

    @Override
    public Article save(Article article) {
        if (article.id == null) {
            article.id = UUID.randomUUID().toString();
        }

        if (!articleMongoRepository.existsById(article.id)) {
            if (articleMongoRepository.findByTitle(article.title) != null) {
                return null;
            } else {
                ArticleMongo articleMongo = new ArticleMongo(article.title, article.content);
                articleMongo.id = article.id;
                articleMongoRepository.save(articleMongo);
                return article;
            }
        } else {
            ArticleMongo existingArticleWithSameTitle = articleMongoRepository.findByTitle(article.title);
            if (existingArticleWithSameTitle != null && !existingArticleWithSameTitle.id.equals(article.id)) {
                return null;
            } else {
                ArticleMongo articleMongo = articleMongoRepository.findById(article.id).orElse(null);
                if (articleMongo != null) {
                    articleMongo.title = article.title;
                    articleMongo.content = article.content;
                    articleMongoRepository.save(articleMongo);
                }
                return article;
            }
        }
    }
}