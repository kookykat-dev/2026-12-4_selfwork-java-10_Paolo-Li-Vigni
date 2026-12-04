package it.aulab.progetto_blog.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;

import it.aulab.progetto_blog.models.Comment;
import it.aulab.progetto_blog.models.Post;

public interface CommentRepository extends ListCrudRepository<Comment, Long> {
    List<Comment> findByEmail(String email);
    List<Comment> findByDate(String date);
    List<Comment> findByPost(Post post);

    @Query(value = "SELECT * FROM comments c WHERE c.email = 'antonred@mail.it'", nativeQuery = true)
    List<Comment> commentsWithSameEmail();

    @Query("SELECT c FROM Comment c WHERE c.email = 'antonred@mail.it'")
    List<Comment> commentsWithSameEmailNonNative();
}
