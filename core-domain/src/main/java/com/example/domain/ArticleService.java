package com.example.domain;

import com.example.domain.bo.ApiResponse;
import com.example.domain.bo.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ArticleService {

    @Autowired
    IDAOArticle daoArticle;

    public ApiResponse<?> getById(String id) {
        Article article = daoArticle.getId(id);
        if (article == null) {
            return new ApiResponse<>("7001", "Article introuvable", null);
        }

        return new ApiResponse<>("2001", "Article récupéré avec succès", article);
    }

    public ApiResponse<?> save(Article articleInput) {
        Article article = daoArticle.save(articleInput);
        if (article == null) {
            return new ApiResponse<>("7002", "Le titre est déjà utilisé", null);
        } else {
            return new ApiResponse<>("2002", "Article créé avec succès", article);
        }
    }

    public ApiResponse<?> getAll(){
        List<Article> articleList = daoArticle.getAll();
        return new ApiResponse<>("2003", "Liste des articles récupérée avec succès", articleList);
    }

    public ApiResponse<?> delete(String id){
        boolean isDeleted = daoArticle.delete(id);
        if (isDeleted) {
            return new ApiResponse<>("2004", "Article supprimé avec succès", true);
        } else {
            return new ApiResponse<>("7003", "Article introuvable ou impossible à supprimer", false);
        }
    }
}