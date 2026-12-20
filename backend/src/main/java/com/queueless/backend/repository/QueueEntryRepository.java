package com.queueless.backend.repository;

import com.queueless.backend.entity.QueueEntry;
import com.queueless.backend.entity.enums.QueueEntryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Collection;
import java.util.List;

public interface QueueEntryRepository extends JpaRepository<QueueEntry, Long> {
    List<QueueEntry> findByQueueIdAndStatusOrderByTokenNumberAsc(Long queueId, QueueEntryStatus status);
    boolean existsByQueueIdAndUserIdAndStatusIn(Long queueId, Long userId, Collection<QueueEntryStatus> statuses);
    List<QueueEntry> findByUserIdOrderByJoinedAtDesc(Long userId);
}