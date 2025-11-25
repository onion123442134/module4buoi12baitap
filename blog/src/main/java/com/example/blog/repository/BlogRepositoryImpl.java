package com.example.blog.repository;

import com.example.blog.model.Blog;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class BlogRepositoryImpl implements IBlogRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Blog> findAll() {
        return em.createQuery("SELECT b FROM Blog b", Blog.class).getResultList();
    }

    @Override
    @Transactional(readOnly = true)
    public Blog findById(Long id) {
        return em.find(Blog.class, id);
    }

    @Override
    public void save(Blog blog) {
        if (blog.getId() == null) {
            em.persist(blog);
        } else {
            em.merge(blog);
        }
    }

    @Override
    public void delete(Long id) {
        Blog blog = em.find(Blog.class, id);
        if (blog != null) {
            em.remove(blog);
        }
    }
}
