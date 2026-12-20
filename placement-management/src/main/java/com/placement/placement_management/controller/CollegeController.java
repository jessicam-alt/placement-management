package com.placement.placement_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.placement.placement_management.model.College;
import com.placement.placement_management.repository.CollegeRepository;

@RestController
@RequestMapping("/api/colleges")
@CrossOrigin(origins = "*")
public class CollegeController {

    private final CollegeRepository repo;

    public CollegeController(CollegeRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<College> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public College create(@RequestBody College college) {
        return repo.save(college);
    }

    @PutMapping("/{id}")
    public College update(@PathVariable Long id,
                          @RequestBody College college) {
        College existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("College not found"));

        existing.setCollegeName(college.getCollegeName());
        existing.setLocation(college.getLocation());

        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "College deleted successfully!";
    }
}