
package se.lexicon.ecommerce.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import se.lexicon.ecommerce.entity.Category;
import se.lexicon.ecommerce.entity.Product;
import se.lexicon.ecommerce.repository.CategoryRepository;
import se.lexicon.ecommerce.repository.ProductRepository;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public void run(String... args) {

        // First, create or retrieve categories
        Category electronics = getOrCreateCategory("Electronics");
        Category books = getOrCreateCategory("Books");
        Category home = getOrCreateCategory("Home & Kitchen");

        // Then, create products and assign categories
        createProductIfMissing(
                "Laptop", "999.99", electronics);

        createProductIfMissing(
                "Smartphone", "599.99", electronics);

        createProductIfMissing(
                "Java Programming Book", "39.99", books);

        createProductIfMissing(
                "Coffee Maker", "79.99", home);
    }

    private Category getOrCreateCategory(String name) {

        return categoryRepository.findByNameIgnoreCase(name)
                .orElseGet(() -> {
                    Category category = new Category();
                    category.setName(name);
                    return categoryRepository.save(category);
                });
    }

    private void createProductIfMissing(
            String name,
            String price,
            Category category) {

        if (!productRepository.existsByNameIgnoreCase(name)) {

            Product product = new Product();
            product.setName(name);
            product.setPrice(new BigDecimal(price));
            product.setCategory(category);

            productRepository.save(product);
        }
    }
}
