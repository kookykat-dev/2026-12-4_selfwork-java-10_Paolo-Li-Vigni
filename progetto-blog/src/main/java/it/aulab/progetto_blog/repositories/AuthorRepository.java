package it.aulab.progetto_blog.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;

import it.aulab.progetto_blog.models.Author;
import java.util.List;


public interface AuthorRepository extends ListCrudRepository<Author, Long>{
    List<Author> findByName(String firstname);
    List<Author> findBySurname(String lastname);
    List<Author> findByNameAndSurname(String firstname, String lastname);
    List<Author> findByEmail(String email);

    @Query(value = "SELECT * FROM authors a WHERE a.firstname = 'Daniele'", nativeQuery = true)
    List<Author> authorsWithSameName();

    @Query("SELECT a FROM Author a WHERE a.name = 'Daniele'")
    List<Author> authorsWithSameNameNonNative();
}
