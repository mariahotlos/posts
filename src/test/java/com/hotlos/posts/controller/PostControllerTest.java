package com.hotlos.posts.controller;

import static org.junit.jupiter.api.Assertions.*;

import com.hotlos.posts.model.Post;
import com.hotlos.posts.model.Status;
import com.hotlos.posts.model.Type;
import com.hotlos.posts.service.PostService;
import org.springframework.test.web.servlet.client.RestTestClient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.core.ParameterizedTypeReference;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

class PostControllerTest {

    RestTestClient restTestClient;
    PostService postService;

    @BeforeEach
    void setUp() {
        postService = Mockito.mock(PostService.class);
        restTestClient = RestTestClient.bindToController(new PostController(postService)).build();
    }

    @Test
    void findAll() {
        Mockito.when(postService.findAll()).thenReturn(
                List.of(new Post())
        );
       List<Post> postList = restTestClient.get()
                .uri("/api/posts")
                .exchange()
                .expectStatus().isOk()
                .expectBody(new ParameterizedTypeReference<List<Post>>() {})
                .returnResult()
                .getResponseBody();
    }

    @Test
    void findById_notFound() {
        Mockito.when(postService.findById(1L)).thenReturn(
                Optional.empty()
        );
        restTestClient.get()
                .uri("/api/content/1")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void findById() {
        Mockito.when(postService.findById(1L)).thenReturn(
                Optional.of(new Post(1L, "My first blog post", "My first blog post", Status.NEW, Type.ARTICLE, LocalDateTime.now(), null))
        );
        Post post = restTestClient.get()
                .uri("/api/posts/1")
                .exchange()
                .expectStatus().isOk()
                .expectBody(new ParameterizedTypeReference<Post>() {})
                .returnResult()
                .getResponseBody();
        assertEquals(1, post.getId());
    }

}