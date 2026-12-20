package com.queueless.backend.entity;

import com.queueless.backend.entity.enums.QueueEntryStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "queue_entries",
       uniqueConstraints = @UniqueConstraint(columnNames = {"queue_id", "token_number"}),
       indexes = {
           @Index(name = "idx_entry_queue_status", columnList = "queue_id, status"),
           @Index(name = "idx_entry_user", columnList = "user_id")
       })
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class QueueEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "queue_id", nullable = false)
    private Queue queue;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private int tokenNumber;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private QueueEntryStatus status = QueueEntryStatus.WAITING;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime joinedAt;

    private LocalDateTime calledAt;
    private LocalDateTime servingStartedAt;
    private LocalDateTime completedAt;
    private LocalDateTime cancelledAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "served_by")
    private User servedBy;

    // Optimistic locking: if two staff members update the same entry at once,
    // the second save fails instead of silently overwriting the first
    @Version
    private Long version;
}