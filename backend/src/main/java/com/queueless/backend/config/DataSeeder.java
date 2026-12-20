package com.queueless.backend.config;

import com.queueless.backend.entity.Organization;
import com.queueless.backend.entity.ServiceOffering;
import com.queueless.backend.repository.OrganizationRepository;
import com.queueless.backend.repository.ServiceOfferingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final OrganizationRepository orgRepo;
    private final ServiceOfferingRepository serviceRepo;

    @Override
    public void run(String... args) {
        if (orgRepo.count() > 0) return; // seed only once

        Organization clinic = orgRepo.save(Organization.builder()
                .name("City Health Clinic")
                .description("General outpatient clinic")
                .address("Sector 18, Noida")
                .build());

        Organization bank = orgRepo.save(Organization.builder()
                .name("Metro Bank - Main Branch")
                .description("Retail banking services")
                .address("Connaught Place, New Delhi")
                .build());

        serviceRepo.save(ServiceOffering.builder()
                .organization(clinic).name("General Consultation")
                .avgServiceMinutes(12).tokenPrefix("GC").build());
        serviceRepo.save(ServiceOffering.builder()
                .organization(clinic).name("Lab Tests")
                .avgServiceMinutes(6).tokenPrefix("LT").build());
        serviceRepo.save(ServiceOffering.builder()
                .organization(bank).name("Account Opening")
                .avgServiceMinutes(20).tokenPrefix("AO").build());
        serviceRepo.save(ServiceOffering.builder()
                .organization(bank).name("Cash Deposit")
                .avgServiceMinutes(5).tokenPrefix("CD").build());
    }
}