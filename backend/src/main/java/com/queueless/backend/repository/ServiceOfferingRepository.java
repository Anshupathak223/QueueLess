package com.queueless.backend.repository;

import com.queueless.backend.entity.ServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering, Long> {
    List<ServiceOffering> findByOrganizationIdAndActiveTrue(Long organizationId);
}