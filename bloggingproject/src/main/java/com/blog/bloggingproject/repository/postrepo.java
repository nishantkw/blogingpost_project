package com.blog.bloggingproject.repository;

import com.blog.bloggingproject.model.post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface postrepo extends JpaRepository<post,Integer> {
}
