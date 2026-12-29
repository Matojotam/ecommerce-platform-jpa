package se.lexicon.ecommerce.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import se.lexicon.ecommerce.entity.*;

import java.math.BigDecimal;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class OrderItemRepositoryTest {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void shouldFindItemsByOrderId() {
        Order order = createOrderWithItem();

        var results = orderItemRepository.findByOrder_Id(order.getId());

        assertThat(results).hasSize(1);
    }

    @Test
    void shouldFindItemsByProductId() {
        Order order = createOrderWithItem();
        Long productId = order.getItems().get(0).getProduct().getId();

        var results = orderItemRepository.findByProduct_Id(productId);

        assertThat(results).hasSize(1);
    }

    @Test
    void shouldFindItemsWithQuantityGreaterThan() {
        createOrderWithItem();

        var results = orderItemRepository.findByQuantityGreaterThan(1);

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getQuantity()).isEqualTo(2);
    }

    private Order createOrderWithItem() {
        Address address = new Address("Test Street", "Växjö", "352 30");

        Customer customer = new Customer();
        customer.setFirstName("Test");
        customer.setLastName("Customer");
        customer.setEmail("test@example.com");
        customer.setAddress(address);
        customerRepository.save(customer);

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

        return orderRepository.save(order);
    }
}