package com.blogAPI.blogAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.blogAPI.blogAPI.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

}