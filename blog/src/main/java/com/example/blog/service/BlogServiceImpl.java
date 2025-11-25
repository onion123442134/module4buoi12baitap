package com.example.blog.service;

import com.example.blog.model.Blog;
import com.example.blog.repository.IBlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BlogServiceImpl implements IBlogService {

    @Autowired
    private IBlogRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<Blog> findAll() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Blog> findById(Long id) {
        return Optional.ofNullable(repository.findById(id));
    }

    @Override
    public void save(Blog blog) {
        repository.save(blog);
    }

    @Override
    public void delete(Long id) {
        repository.delete(id);
    }
}
