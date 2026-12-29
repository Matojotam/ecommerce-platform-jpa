package se.lexicon.ecommerce.repository;

import se.lexicon.ecommerce.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository
        extends JpaRepository<Category, Long> {

    // Required queries

    Optional<Category> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    // Optional / advanced queries

    List<Category> findByNameContainingIgnoreCase(String keyword);
}