package com.insurance.service;

import com.insurance.exception.PolicyNotFoundException;
import com.insurance.exception.DuplicatePolicyException;
import com.insurance.model.Policy;
import com.insurance.model.PolicyStatus;
import com.insurance.model.PolicyType;
import com.insurance.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PolicyService {

    private final PolicyRepository policyRepository;

    @Autowired
    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id)
                .orElseThrow(() -> new PolicyNotFoundException("Policy not found with id: " + id));
    }

    public Policy getPolicyByNumber(String policyNumber) {
        return policyRepository.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new PolicyNotFoundException("Policy not found with number: " + policyNumber));
    }

    public List<Policy> getPoliciesByHolder(String policyholderName) {
        return policyRepository.findByPolicyholderName(policyholderName);
    }

    public List<Policy> getPoliciesByType(PolicyType type) {
        return policyRepository.findByType(type);
    }

    public List<Policy> getPoliciesByStatus(PolicyStatus status) {
        return policyRepository.findByStatus(status);
    }

    public Policy createPolicy(Policy policy) {
        if (policyRepository.existsByPolicyNumber(policy.getPolicyNumber())) {
            throw new DuplicatePolicyException("Policy already exists with number: " + policy.getPolicyNumber());
        }
        return policyRepository.save(policy);
    }

    public Policy updatePolicy(Long id, Policy policyDetails) {
        Policy policy = getPolicyById(id);
        
        policy.setPolicyholderName(policyDetails.getPolicyholderName());
        policy.setType(policyDetails.getType());
        policy.setPremiumAmount(policyDetails.getPremiumAmount());
        policy.setCoverageAmount(policyDetails.getCoverageAmount());
        policy.setStartDate(policyDetails.getStartDate());
        policy.setEndDate(policyDetails.getEndDate());
        policy.setStatus(policyDetails.getStatus());
        
        return policyRepository.save(policy);
    }

    public Policy cancelPolicy(Long id) {
        Policy policy = getPolicyById(id);
        policy.setStatus(PolicyStatus.CANCELLED);
        return policyRepository.save(policy);
    }

    public void deletePolicy(Long id) {
        Policy policy = getPolicyById(id);
        policyRepository.delete(policy);
    }
}
