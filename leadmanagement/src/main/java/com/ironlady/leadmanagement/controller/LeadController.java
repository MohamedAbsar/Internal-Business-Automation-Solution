package com.ironlady.leadmanagement.controller;

import com.ironlady.leadmanagement.entity.Lead;
import com.ironlady.leadmanagement.service.LeadService;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leads")
@CrossOrigin
public class LeadController {
    
    private final LeadService service;

    public LeadController(LeadService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Lead createLead(@RequestBody Lead lead) {
        return service.createLead(lead);
    }

    // READ
    @GetMapping
    public List<Lead> getAllLeads() {
        return service.getAllLeads();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Lead updateLead(@PathVariable Long id, @RequestBody Lead lead) {
        return service.updateLead(id, lead);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteLead(@PathVariable Long id) {
        service.deleteLead(id);
    }
}

