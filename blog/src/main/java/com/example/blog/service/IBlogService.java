package com.example.blog.service;

import com.example.blog.model.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IBlogService extends IGenerateService<Blog> {

    Page<Blog> findAll(org.springframework.data.domain.Pageable pageable);

    Page<Blog> searchByTitle(String title, Pageable pageable);

    Page<Blog> findByCategory(Long categoryId, Pageable pageable);

    long countBlogs();
}
