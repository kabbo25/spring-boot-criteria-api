package com.codemania.criteriaapi.controller;

import com.codemania.criteriaapi.dto.UserRequest;
import com.codemania.criteriaapi.dto.UserResponse;
import com.codemania.criteriaapi.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

/**
 * Simple REST Controller for beginners learning Criteria API
 *
 * Test these endpoints using curl or Postman:
 * 1. GET /api/users              - Get all users
 * 2. GET /api/users/{id}         - Get user by ID
 * 3. GET /api/users/active       - Get active users only
 * 4. GET /api/users/department/{id} - Get users by department
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Get all users
     * Example: GET http://localhost:8080/api/users
     */
//    @GetMapping
//    public ResponseEntity<List<UserResponse>> getAllUsers() {
//        List<UserResponse> users = userService.getAllUsers();
//        return ResponseEntity.ok(users);
//    }

    /**
     * Get user by ID
     * Example: GET http://localhost:8080/api/users/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    /**
     * Get all active users
     * Example: GET http://localhost:8080/api/users/active
     *
     * Demonstrates 3 ways to access request headers:
     * 1. Using HttpServletRequest to get all headers
     * 2. Using @RequestHeader for specific headers
     * 3. Using HttpHeaders object
     */
    @GetMapping("/active")
    public ResponseEntity<List<UserResponse>> getActiveUsers(
            HttpServletRequest request,
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @RequestHeader HttpHeaders headers) {

        // Method 1: Print ALL headers using HttpServletRequest
        log.info("========== ALL REQUEST HEADERS ==========");
        Collections.list(request.getHeaderNames()).forEach(headerName -> {
            String headerValue = request.getHeader(headerName);
            log.info("{}: {}", headerName, headerValue);
        });

        // Method 2: Print specific header using @RequestHeader
        log.info("========== SPECIFIC HEADERS ==========");
        log.info("Authorization header: {}", authHeader);

        // Method 3: Print headers using HttpHeaders object
        log.info("========== USING HttpHeaders OBJECT ==========");
        headers.forEach((key, value) -> {
            log.info("{}: {}", key, value);
        });

        List<UserResponse> users = userService.getActiveUsers();
        return ResponseEntity.ok(users);
    }
//
//    /**
//     * Get users by department ID
//     * Example: GET http://localhost:8080/api/users/department/1
//     */
    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<UserResponse>> getUsersByDepartment(@PathVariable Long departmentId) {
        List<UserResponse> users = userService.getUsersByDepartment(departmentId);
        return ResponseEntity.ok(users);
    }

    @PostMapping("/create")
    public ResponseEntity<?> createNewUser(@RequestBody UserRequest userRequest){
        return ResponseEntity.ok(userService.createNewUser(userRequest));
    }
}
