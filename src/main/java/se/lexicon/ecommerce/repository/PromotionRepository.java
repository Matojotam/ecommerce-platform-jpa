package se.lexicon.ecommerce.repository;

import se.lexicon.ecommerce.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PromotionRepository
        extends JpaRepository<Promotion, Long> {

    // Required query

    @Query("""
        SELECT p FROM Promotion p
        WHERE p.startDate <= :date
        AND (p.endDate IS NULL OR p.endDate >= :date)
        """)
    List<Promotion> findActivePromotions(
            @Param("date") LocalDate date
    );

    // Optional / advanced queries

    Optional<Promotion> findByCode(String code);

    List<Promotion> findByStartDateAfter(LocalDate date);

    List<Promotion> findByEndDateBefore(LocalDate date);

    List<Promotion> findByEndDateIsNull();

    default List<Promotion> findActivePromotionsToday() {
        return findActivePromotions(LocalDate.now());
    }
}