package com.placement.placement_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.placement_management.model.College;

public interface CollegeRepository extends JpaRepository<College, Long> {

}