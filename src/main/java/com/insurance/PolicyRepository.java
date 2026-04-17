package com.insurance.repository;

import com.insurance.model.Policy;
import com.insurance.model.PolicyStatus;
import com.insurance.model.PolicyType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {
    
    Optional<Policy> findByPolicyNumber(String policyNumber);
    
    List<Policy> findByPolicyholderName(String policyholderName);
    
    List<Policy> findByType(PolicyType type);
    
    List<Policy> findByStatus(PolicyStatus status);
    
    boolean existsByPolicyNumber(String policyNumber);
}
