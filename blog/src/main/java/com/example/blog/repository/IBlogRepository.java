package com.example.blog.repository;

import com.example.blog.model.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBlogRepository extends JpaRepository<Blog, Long> {

    // Tìm blog theo tiêu đề (ignore case) with paging
    Page<Blog> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // Tìm blog theo categoryId with paging
    Page<Blog> findByCategoryId(Long categoryId, Pageable pageable);

    // JpaRepository already provides: Page<Blog> findAll(Pageable pageable);
}
