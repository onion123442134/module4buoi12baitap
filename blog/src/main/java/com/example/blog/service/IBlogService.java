package com.example.blog.service;

import com.example.blog.model.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IBlogService extends IGenerateService<Blog> {

    Page<Blog> findAll(org.springframework.data.domain.Pageable pageable);

    Page<Blog> searchByTitle(String title, Pageable pageable);

    Page<Blog> findByCategory(Long categoryId, Pageable pageable);

    List<Blog> searchByTitle(String keyword);
    long countBlogs();
}
