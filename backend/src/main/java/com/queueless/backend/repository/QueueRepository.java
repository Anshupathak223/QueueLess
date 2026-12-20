package com.queueless.backend.repository;

import com.queueless.backend.entity.Queue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface QueueRepository extends JpaRepository<Queue, Long> {
    Optional<Queue> findByServiceOfferingIdAndQueueDate(Long serviceId, LocalDate date);
    // The locking query for token generation gets added here in Module 7
}