package com.insurance.config;

import com.insurance.model.Policy;
import com.insurance.model.PolicyStatus;
import com.insurance.model.PolicyType;
import com.insurance.repository.PolicyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(PolicyRepository repository) {
        return args -> {
            // Create sample policies
            Policy autoPolicy = new Policy(
                    "AUTO-2024-001",
                    "John Smith",
                    PolicyType.AUTO,
                    new BigDecimal("1200.00"),
                    new BigDecimal("50000.00"),
                    LocalDate.of(2024, 1, 1),
                    LocalDate.of(2025, 1, 1)
            );
            autoPolicy.setStatus(PolicyStatus.ACTIVE);

            Policy homePolicy = new Policy(
                    "HOME-2024-002",
                    "Jane Doe",
                    PolicyType.HOME,
                    new BigDecimal("2500.00"),
                    new BigDecimal("300000.00"),
                    LocalDate.of(2024, 3, 15),
                    LocalDate.of(2025, 3, 15)
            );
            homePolicy.setStatus(PolicyStatus.ACTIVE);

            Policy healthPolicy = new Policy(
                    "HEALTH-2024-003",
                    "John Smith",
                    PolicyType.HEALTH,
                    new BigDecimal("800.00"),
                    new BigDecimal("100000.00"),
                    LocalDate.of(2024, 6, 1),
                    LocalDate.of(2025, 6, 1)
            );
            healthPolicy.setStatus(PolicyStatus.ACTIVE);

            Policy lifePolicy = new Policy(
                    "LIFE-2023-004",
                    "Robert Johnson",
                    PolicyType.LIFE,
                    new BigDecimal("5000.00"),
                    new BigDecimal("1000000.00"),
                    LocalDate.of(2023, 1, 1),
                    LocalDate.of(2043, 1, 1)
            );
            lifePolicy.setStatus(PolicyStatus.ACTIVE);

            Policy businessPolicy = new Policy(
                    "BIZ-2024-005",
                    "Tech Solutions Inc",
                    PolicyType.BUSINESS,
                    new BigDecimal("15000.00"),
                    new BigDecimal("5000000.00"),
                    LocalDate.of(2024, 2, 1),
                    LocalDate.of(2025, 2, 1)
            );
            businessPolicy.setStatus(PolicyStatus.ACTIVE);

            // Save all policies
            repository.save(autoPolicy);
            repository.save(homePolicy);
            repository.save(healthPolicy);
            repository.save(lifePolicy);
            repository.save(businessPolicy);

            System.out.println("Sample insurance policies have been loaded into the database!");
        };
    }
}
