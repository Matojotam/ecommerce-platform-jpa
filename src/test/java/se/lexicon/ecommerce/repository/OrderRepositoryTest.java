package se.lexicon.ecommerce.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import se.lexicon.ecommerce.entity.*;

import java.math.BigDecimal;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    // Add the correct CustomerRepository type from your Part 1 project.
    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void shouldFindOrdersByCustomerId() {
        Customer customer = createCustomer();
        Order order = createOrder(customer);

        orderRepository.save(order);

        var results = orderRepository.findByCustomer_Id(customer.getId());

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getCustomer().getId())
                .isEqualTo(customer.getId());
    }

    @Test
    void shouldFindOrdersByStatusWithItems() {
        Customer customer = createCustomer();
        Order order = createOrder(customer);

        orderRepository.save(order);

        var results = orderRepository.findByStatus(OrderStatus.CREATED);

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getItems()).hasSize(1);
    }

    private Customer createCustomer() {
        Address address = new Address(
                "Test Street",
                "Växjö",
                "352 30"
        );

        Customer customer = new Customer();
        customer.setFirstName("Test");
        customer.setLastName("Customer");
        customer.setEmail("test@example.com");
        customer.setAddress(address);

        return customerRepository.save(customer);
    }

    private Order createOrder(Customer customer) {
        Category category = new Category();
        category.setName("Test Category");
        categoryRepository.save(category);

        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(new BigDecimal("25.00"));
        product.setCategory(category);
        productRepository.save(product);

        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(Instant.now());
        order.setStatus(OrderStatus.CREATED);

        OrderItem item = new OrderItem();
        item.setProduct(product);
        item.setQuantity(2);
        item.setPriceAtPurchase(new BigDecimal("25.00"));

        order.addItem(item);

        return order;
    }
}