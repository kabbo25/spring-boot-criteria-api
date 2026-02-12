package com.codemania.criteriaapi.repository;

import com.codemania.criteriaapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    // JpaSpecificationExecutor provides Criteria API support
    // No need to write custom implementation - Spring Data JPA handles it
}
