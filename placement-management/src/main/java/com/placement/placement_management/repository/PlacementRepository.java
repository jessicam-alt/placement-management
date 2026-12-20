package com.placement.placement_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.placement_management.model.Placement;

public interface PlacementRepository extends JpaRepository<Placement, Long> {
}