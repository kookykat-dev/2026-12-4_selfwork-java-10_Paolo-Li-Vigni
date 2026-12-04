package it.aulab.progetto_blog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import it.aulab.progetto_blog.models.Author;
import it.aulab.progetto_blog.models.Comment;
import it.aulab.progetto_blog.models.Post;
import it.aulab.progetto_blog.repositories.AuthorRepository;
import it.aulab.progetto_blog.repositories.CommentRepository;
import it.aulab.progetto_blog.repositories.PostRepository;

@RestController
@RequestMapping("/api/posts")
public class PostRestController {

    @Autowired
    PostRepository postRepository;

    @Autowired
    AuthorRepository authorRepository;

    @Autowired
    CommentRepository commentRepository;

    @GetMapping
    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    @GetMapping("{id}")
    public Post getPost(@PathVariable("id") Long id){
        return postRepository.findById(id).get();
    }

    @PostMapping
    public Post createPost (@RequestBody Post post){
        if (post.getAuthor() != null && post.getAuthor().getId() != null) {
            Author author = authorRepository.findById(post.getAuthor().getId()).get();
            post.setAuthor(author);
        }
        return postRepository.save(post);
    }

    @PutMapping("{id}")
    public Post updatePost (@PathVariable("id") Long id, @RequestBody Post post){
        post.setId(id);
        if (post.getAuthor() != null && post.getAuthor().getId() != null) {
            Author author = authorRepository.findById(post.getAuthor().getId()).get();
            post.setAuthor(author);
        }
        return postRepository.save(post);
    }

    @DeleteMapping("{id}")
    public void deletePost (@PathVariable("id") Long id){
        if (postRepository.existsById(id)) {
            Post post = postRepository.findById(id).get();
            List<Comment> postComments = post.getComments();
            for (Comment comment : postComments){
                commentRepository.delete(comment);
            }
            postRepository.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found");
        }
    }
}
