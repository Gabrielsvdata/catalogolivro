
package repository;

import model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    Author findByName(String name);
    List<Author> findByBirthYearLessThanEqualAndDeathYearGreaterThanEqual(int year, int year2);
}
