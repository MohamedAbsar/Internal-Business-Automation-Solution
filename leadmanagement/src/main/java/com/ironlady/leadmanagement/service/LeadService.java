package com.ironlady.leadmanagement.service;

import com.ironlady.leadmanagement.entity.Lead;
import com.ironlady.leadmanagement.repository.LeadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeadService {

    private final LeadRepository repository;

    public LeadService(LeadRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Lead createLead(Lead lead) {
        lead.setStatus("NEW");
        return repository.save(lead);
    }

    // READ
    public List<Lead> getAllLeads() {
        return repository.findAll();
    }

    // UPDATE
    public Lead updateLead(Long id, Lead lead) {
        Lead existing = repository.findById(id).orElseThrow();
        existing.setStatus(lead.getStatus());
        return repository.save(existing);
    }

    // DELETE
    public void deleteLead(Long id) {
        repository.deleteById(id);
    }
}

