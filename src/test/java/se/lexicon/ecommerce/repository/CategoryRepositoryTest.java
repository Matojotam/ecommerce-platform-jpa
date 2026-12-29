package se.lexicon.ecommerce.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import se.lexicon.ecommerce.entity.Category;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void shouldFindCategoryByNameIgnoringCase() {
        Category category = new Category();
        category.setName("Electronics");
        categoryRepository.save(category);

        var result = categoryRepository.findByNameIgnoreCase("electronics");

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Electronics");
    }

    @Test
    void shouldCheckIfCategoryExistsIgnoringCase() {
        Category category = new Category();
        category.setName("Books");
        categoryRepository.save(category);

        boolean exists = categoryRepository.existsByNameIgnoreCase("books");

        assertThat(exists).isTrue();
    }
}