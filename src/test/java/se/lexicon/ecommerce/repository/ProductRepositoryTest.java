
package se.lexicon.ecommerce.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import se.lexicon.ecommerce.entity.Category;
import se.lexicon.ecommerce.entity.Product;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void shouldFindProductsByCategoryName() {

        Category category = new Category();
        category.setName("Electronics");

        categoryRepository.save(category);

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(new BigDecimal("999.99"));
        product.setCategory(category);

        productRepository.save(product);

        var results = productRepository
                .findByCategory_NameIgnoreCase("electronics");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Laptop");
    }

    @Test
    void shouldFindProductsWithinPriceRange() {

        Category category = new Category();
        category.setName("Books");

        categoryRepository.save(category);

        Product product = new Product();
        product.setName("Java Book");
        product.setPrice(new BigDecimal("39.99"));
        product.setCategory(category);

        productRepository.save(product);

        var results = productRepository.findByPriceBetween(
                new BigDecimal("30.00"),
                new BigDecimal("50.00")
        );

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Java Book");
    }

    @Test
    void shouldCheckProductNameIgnoringCase() {

        Category category = new Category();
        category.setName("Electronics");

        categoryRepository.save(category);

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(new BigDecimal("999.99"));
        product.setCategory(category);

        productRepository.save(product);

        assertThat(productRepository
                .existsByNameIgnoreCase("laptop")).isTrue();
    }
}
