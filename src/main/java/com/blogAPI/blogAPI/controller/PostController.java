package com.blogAPI.blogAPI.controller;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.blogAPI.blogAPI.entity.Post;
import com.blogAPI.blogAPI.service.PostService;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private PostService postService;

    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postService.createPost(post);
    }

    @GetMapping
    public Page<Post> getPosts(Pageable pageable) {
        return postService.getAllPosts(pageable);
       
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deletePost(@PathVariable Long id) {

        postService.deletePost(id);

        return "Post deleted successfully";
    }
}