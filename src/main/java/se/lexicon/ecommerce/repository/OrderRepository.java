package se.lexicon.ecommerce.repository;

import se.lexicon.ecommerce.entity.Order;
import se.lexicon.ecommerce.entity.OrderStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    // Required queries

    List<Order> findByCustomer_Id(Long customerId);

    // Avoid the N+1 problem by fetching items together with orders
    @EntityGraph(attributePaths = "items")
    List<Order> findByStatus(OrderStatus status);

    // Optional / advanced queries

    List<Order> findByOrderDateAfter(Instant date);

    List<Order> findByOrderDateBetween(
            Instant startDate,
            Instant endDate
    );

    List<Order> findDistinctByItems_Product_Id(Long productId);

    long countByStatus(OrderStatus status);

    List<Order> findByCustomer_IdAndStatus(
            Long customerId,
            OrderStatus status
    );
}