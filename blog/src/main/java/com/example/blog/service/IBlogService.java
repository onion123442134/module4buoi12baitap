package com.example.blog.service;

import com.example.blog.model.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IBlogService extends IGenerateService<Blog> {

    // Paging + sorting
    Page<Blog> findAll(org.springframework.data.domain.Pageable pageable);

    // Search with paging
    Page<Blog> searchByTitle(String title, Pageable pageable);

    // Find by category id with paging
    Page<Blog> findByCategory(Long categoryId, Pageable pageable);

    // Đếm tổng số blog
    long countBlogs();
}
