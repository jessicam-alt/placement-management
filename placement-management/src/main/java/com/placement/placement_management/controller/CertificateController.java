package com.placement.placement_management.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.placement.placement_management.model.Certificate;
import com.placement.placement_management.repository.CertificateRepository;

@RestController
@RequestMapping("/api/certificates")
@CrossOrigin(origins = "*")
public class CertificateController {

    private final CertificateRepository repo;

    public CertificateController(CertificateRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Certificate> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Certificate create(@RequestBody Certificate certificate) {
        return repo.save(certificate);
    }

    @PutMapping("/{id}")
    public Certificate update(@PathVariable Long id,
                              @RequestBody Certificate certificate) {
        Certificate existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found"));

        existing.setCertificateName(certificate.getCertificateName());
        existing.setIssuedBy(certificate.getIssuedBy());
        existing.setStudentName(certificate.getStudentName());
        existing.setIssueDate(certificate.getIssueDate());

        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "Certificate deleted successfully!";
    }
}