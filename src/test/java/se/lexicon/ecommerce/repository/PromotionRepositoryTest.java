package se.lexicon.ecommerce.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import se.lexicon.ecommerce.entity.Promotion;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class PromotionRepositoryTest {

    @Autowired
    private PromotionRepository promotionRepository;

    @Test
    void shouldFindPromotionsActiveOnGivenDate() {
        LocalDate testDate = LocalDate.of(2026, 6, 15);

        // Active: date is within the promotion period
        Promotion active = new Promotion();
        active.setCode("SUMMER2026");
        active.setStartDate(LocalDate.of(2026, 6, 1));
        active.setEndDate(LocalDate.of(2026, 6, 30));
        promotionRepository.save(active);

        // Active: no end date
        Promotion noEndDate = new Promotion();
        noEndDate.setCode("ONGOING2026");
        noEndDate.setStartDate(LocalDate.of(2026, 1, 1));
        noEndDate.setEndDate(null);
        promotionRepository.save(noEndDate);

        // Not active yet
        Promotion future = new Promotion();
        future.setCode("FUTURE2026");
        future.setStartDate(LocalDate.of(2026, 7, 1));
        future.setEndDate(LocalDate.of(2026, 7, 31));
        promotionRepository.save(future);

        List<Promotion> results =
                promotionRepository.findActivePromotions(testDate);

        assertThat(results)
                .extracting(Promotion::getCode)
                .containsExactlyInAnyOrder("SUMMER2026", "ONGOING2026");
    }
}