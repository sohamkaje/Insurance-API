package com.insurance.controller;

import com.insurance.model.Policy;
import com.insurance.model.PolicyStatus;
import com.insurance.model.PolicyType;
import com.insurance.service.PolicyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    private final PolicyService policyService;

    @Autowired
    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @GetMapping
    public ResponseEntity<List<Policy>> getAllPolicies() {
        List<Policy> policies = policyService.getAllPolicies();
        return ResponseEntity.ok(policies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Policy> getPolicyById(@PathVariable Long id) {
        Policy policy = policyService.getPolicyById(id);
        return ResponseEntity.ok(policy);
    }

    @GetMapping("/number/{policyNumber}")
    public ResponseEntity<Policy> getPolicyByNumber(@PathVariable String policyNumber) {
        Policy policy = policyService.getPolicyByNumber(policyNumber);
        return ResponseEntity.ok(policy);
    }

    @GetMapping("/holder/{policyholderName}")
    public ResponseEntity<List<Policy>> getPoliciesByHolder(@PathVariable String policyholderName) {
        List<Policy> policies = policyService.getPoliciesByHolder(policyholderName);
        return ResponseEntity.ok(policies);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Policy>> getPoliciesByType(@PathVariable PolicyType type) {
        List<Policy> policies = policyService.getPoliciesByType(type);
        return ResponseEntity.ok(policies);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Policy>> getPoliciesByStatus(@PathVariable PolicyStatus status) {
        List<Policy> policies = policyService.getPoliciesByStatus(status);
        return ResponseEntity.ok(policies);
    }

    @PostMapping
    public ResponseEntity<Policy> createPolicy(@Valid @RequestBody Policy policy) {
        Policy createdPolicy = policyService.createPolicy(policy);
        return new ResponseEntity<>(createdPolicy, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Policy> updatePolicy(@PathVariable Long id, @Valid @RequestBody Policy policyDetails) {
        Policy updatedPolicy = policyService.updatePolicy(id, policyDetails);
        return ResponseEntity.ok(updatedPolicy);
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Policy> cancelPolicy(@PathVariable Long id) {
        Policy cancelledPolicy = policyService.cancelPolicy(id);
        return ResponseEntity.ok(cancelledPolicy);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePolicy(@PathVariable Long id) {
        policyService.deletePolicy(id);
        return ResponseEntity.noContent().build();
    }
}
