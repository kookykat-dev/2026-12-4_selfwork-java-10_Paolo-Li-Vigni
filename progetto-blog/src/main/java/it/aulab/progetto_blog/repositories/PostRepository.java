package it.aulab.progetto_blog.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;

import it.aulab.progetto_blog.models.Author;
import it.aulab.progetto_blog.models.Post;

public interface PostRepository extends ListCrudRepository<Post, Long> {
    List<Post> findByTitle(String title);
    List<Post> findByPublishDate(String publishDate);
    List<Post> findByAuthor(Author author);

    @Query(value = "SELECT * FROM posts p WHERE p.title = 'Lorem ipsum'", nativeQuery = true)
    List<Post> postsWithSameTitle();

    @Query("SELECT p FROM Post p WHERE p.title = 'Lorem ipsum'")
    List<Post> postsWithSameTitleNonNative();
}
