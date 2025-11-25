package com.example.blog.repository;

import com.example.blog.model.Blog;

import java.util.List;

public interface IBlogRepository {

    List<Blog> findAll();

    Blog findById(Long id);

    void save(Blog blog);

    void delete(Long id);
}
