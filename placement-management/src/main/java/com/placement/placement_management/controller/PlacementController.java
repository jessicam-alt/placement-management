package com.placement.placement_management.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.placement.placement_management.model.Placement;
import com.placement.placement_management.repository.PlacementRepository;

@RestController
@RequestMapping("/api/placements")
@CrossOrigin(origins = "*")
public class PlacementController {

    private final PlacementRepository repo;

    public PlacementController(PlacementRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Placement> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Placement create(@RequestBody Placement placement) {
        return repo.save(placement);
    }

    @PutMapping("/{id}")
    public Placement update(@PathVariable Long id,
                            @RequestBody Placement placement) {
        Placement existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Placement not found"));

        existing.setCompanyName(placement.getCompanyName());
        existing.setJobRole(placement.getJobRole());
        existing.setPlacementDate(placement.getPlacementDate());
        existing.setEligibility(placement.getEligibility());

        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "Placement deleted successfully!";
    }
}