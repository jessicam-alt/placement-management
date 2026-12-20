package com.placement.placement_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.placement_management.model.Certificate;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
}