package it.aulab.progetto_blog.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import it.aulab.progetto_blog.dtos.PostDto;
import it.aulab.progetto_blog.models.Author;
import it.aulab.progetto_blog.models.Comment;
import it.aulab.progetto_blog.models.Post;
import it.aulab.progetto_blog.repositories.CommentRepository;
import it.aulab.progetto_blog.repositories.PostRepository;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public List<PostDto> readAll() {
        List<PostDto> dtos = new ArrayList<PostDto>();
        for (Post post : postRepository.findAll()) {
            PostDto dto = mapper.map(post, PostDto.class);
            dto.setNumberOfComments(post.getComments().size());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public PostDto read(Long id) {
        Optional<Post> optPost = postRepository.findById(id);
        if (optPost.isPresent()) {
            Post post = optPost.get();
            PostDto dto = mapper.map(post, PostDto.class);
            dto.setNumberOfComments(post.getComments().size());
            return dto;
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post id = " + id + " not found");
        }
    }

    @Override
    public List<PostDto> read(String title) {
        if (title == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        List<PostDto> dtos = new ArrayList<PostDto>();
        for (Post post : postRepository.findByTitle(title)) {
            PostDto dto = mapper.map(post, PostDto.class);
            dto.setNumberOfComments(post.getComments().size());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public List<PostDto> readByAuthor(Author author) {
        if (author == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        List<PostDto> dtos = new ArrayList<PostDto>();
        for (Post post : postRepository.findByAuthor(author)) {
            PostDto dto = mapper.map(post, PostDto.class);
            dto.setNumberOfComments(post.getComments().size());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public PostDto create(Post post) {
        if (post.getTitle() == null || post.getBody() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return mapper.map(postRepository.save(post), PostDto.class);
    }

    @Override
    public PostDto update(Long id, Post post) {
        if (postRepository.existsById(id)) {
            post.setId(id);
            return mapper.map(postRepository.save(post), PostDto.class);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }

    @Override
    public void delete(Long id) {
        if (postRepository.existsById(id)) {
            Post post = postRepository.findById(id).get();
            List<Comment> postComments = post.getComments();
            for (Comment comment : postComments) {
                commentRepository.delete(comment);
            }
            postRepository.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found");
        }
    }
}
