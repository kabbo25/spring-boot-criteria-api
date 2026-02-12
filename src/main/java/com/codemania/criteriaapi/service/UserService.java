package com.codemania.criteriaapi.service;

import com.codemania.criteriaapi.dto.UserRequest;
import com.codemania.criteriaapi.dto.UserResponse;
import com.codemania.criteriaapi.model.User;

import com.codemania.criteriaapi.model.Department_;
import com.codemania.criteriaapi.model.User_;
import com.codemania.criteriaapi.repository.UserRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * UserService - Business logic layer
 *
 * TODO: Implement these methods using Criteria API via UserSpecification
 *
 * Pattern to follow:
 * 1. Call UserSpecification method to get Specification<User>
 * 2. Use userRepository.findAll(spec) to execute the query
 * 3. Convert List<User> to List<UserResponse>
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final EntityManager entityManager;

    /**
     * TODO: Get all users from database
     *
     * Hint: Use userRepository.findAll() - no Criteria API needed for this one!
     *
     * @return List of all users as UserResponse DTOs
     */
//    public List<UserResponse> getAllUsers() {
//        // TODO: Implement this method
//        // Step 1: Get all users from repository
//        // Step 2: Convert List<User> to List<UserResponse> using stream().map()
//        throw new UnsupportedOperationException("TODO: Implement getAllUsers() method");
//    }

    /**
     * TODO: Get user by ID
     *
     * Hint: Use userRepository.findById(id)
     *
     * @param id - User ID
     * @return User as UserResponse DTO
     */
    public UserResponse getUserById(Long id) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> query = cb.createQuery(User.class);
        Root<User> root = query.from(User.class);
        Predicate condition = cb.equal(root.get(User_.ID), id);  // Type-safe using metamodel
        query.where(condition);

        try {
            User result = entityManager.createQuery(query).getSingleResult();
            return UserResponse.from(result);
        } catch (NoResultException e) {
            throw new RuntimeException("User not found with id: " + id);
        }
    }


    /**
     * TODO: Get all active users using Criteria API
     *
     * Hint:
     * 1. Get Specification from UserSpecification.isActive(true)
     * 2. Use userRepository.findAll(spec)
     * 3. Convert to UserResponse list
     *
     * @return List of active users as UserResponse DTOs
     */
    public List<UserResponse> getActiveUsers() {
        // TODO: Implement this method using Criteria API
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> query= cb.createQuery(User.class);
        Root<User> user = query.from(User.class);
        Predicate condition = cb.equal(user.get(User_.ACTIVE), true);
        query.where(condition);
        List<User> userList = entityManager.createQuery(query).getResultList();
        return userList.stream().map(UserResponse::from).toList();
        // return users.stream().map(UserResponse::from).collect(Collectors.toList());
      //  throw new UnsupportedOperationException("TODO: Implement getActiveUsers() using Criteria API");
    }

    /**
     * Get users by department ID using Criteria API
     *
     * This method demonstrates navigating relationships in Criteria API:
     * - Uses User_.department to navigate the ManyToOne relationship
     * - Uses Department_.id to access the department's ID field
     * - Creates a predicate to filter users by department
     *
     * @param departmentId - Department ID
     * @return List of users in the department as UserResponse DTOs
     */
    public List<UserResponse> getUsersByDepartment(Long departmentId) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> query = cb.createQuery(User.class);
        Root<User> user = query.from(User.class);

        // Navigate to department relationship and filter by department ID
        Predicate condition = cb.equal(user.get(User_.department).get(Department_.id), departmentId);
        query.where(condition);

        List<User> userList = entityManager.createQuery(query).getResultList();
        return userList.stream().map(UserResponse::from).toList();
    }
    @Transactional
    public User createNewUser(UserRequest newUser){
        User createdUser = new User();
        createdUser.setUsername(newUser.username());
        createdUser.setEmail(newUser.email());
        createdUser.setActive(newUser.active());
        createdUser = userRepository.save(createdUser);
        return createdUser;
    }
}
