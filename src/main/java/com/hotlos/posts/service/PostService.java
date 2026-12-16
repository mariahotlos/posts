package com.hotlos.posts.service;

import com.hotlos.posts.model.Post;
import com.hotlos.posts.repository.PostRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Transactional(readOnly = true)
    public List<Post> findAll() {
        return postRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Post> findById(Long id) {
        return postRepository.findById(id);
    }

    @Transactional
    public Post create(Post post) {
        post.setDateCreated(LocalDateTime.now());
        return postRepository.save(post);
    }

    @Transactional
    public Post update(Post post, Long id) {
        Post updatedPost = postRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        updatedPost.setTitle(post.getTitle());
        updatedPost.setContent(post.getContent());
        updatedPost.setDateUpdated(LocalDateTime.now());
        updatedPost.setStatus(post.getStatus());
        updatedPost.setType(post.getType());
        updatedPost.setDateUpdated(LocalDateTime.now());
        return postRepository.save(updatedPost);
    }

    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        return postRepository.existsById(id);
    }

    @Transactional
    public void delete(Long id) {
        Optional<Post> post = postRepository.findById(id);
        post.ifPresent(p -> postRepository.delete(p));
    }
}
