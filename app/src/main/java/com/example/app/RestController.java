package com.example.app;

import com.example.domain.ArticleService;
import com.example.domain.bo.ApiResponse;
import com.example.domain.bo.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    @Autowired
    ArticleService articleService;

    @GetMapping("/id/{id}")
    public ApiResponse<?> getId(@PathVariable String id) {
        return articleService.getById(id);
    }

    @PostMapping("/save")
    public ApiResponse<?> save(@RequestBody Article article) {
        return articleService.save(article);
    }

    @GetMapping("/articles")
    public ApiResponse<?> getAll() {
        return articleService.getAll();
    }

    @DeleteMapping({"/delete/{id}", "/articles/{id}"})
    public ApiResponse<?> delete(@PathVariable String id) {
        return articleService.delete(id);
    }
}