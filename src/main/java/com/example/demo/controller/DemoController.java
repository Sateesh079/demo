package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    /**
     * GET API
     * URL: GET /api/demo/hello
     */
    @GetMapping("/hello")
    public ResponseEntity<Map<String, Object>> hello() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("message", "Hello from Demo REST API");
        response.put("timestamp", new Date());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok(LocalDateTime.now().toString());
    }

    /**
     * GET API
     * URL: GET /api/demo/users
     */
    @GetMapping("/users")
    public ResponseEntity<List<Map<String, Object>>> getUsers() {

        List<Map<String, Object>> users = new ArrayList<>();

        users.add(Map.of(
                "id", 1,
                "name", "John Doe",
                "email", "john@example.com"
        ));

        users.add(Map.of(
                "id", 2,
                "name", "Jane Smith",
                "email", "jane@example.com"
        ));

        users.add(Map.of(
                "id", 3,
                "name", "David Wilson",
                "email", "david@example.com"
        ));

        return ResponseEntity.ok(users);
    }

    /**
     * POST API
     * URL: POST /api/demo/users
     */
    @PostMapping("/users")
    public ResponseEntity<Map<String, Object>> createUser(
            @RequestBody Map<String, Object> request) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("message", "User created successfully");
        response.put("data", request);

        return ResponseEntity.ok(response);
    }

    /**
     * DELETE API
     * URL: DELETE /api/demo/users/{id}
     */
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(
            @PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("message", "User deleted successfully");
        response.put("deletedUserId", id);

        return ResponseEntity.ok(response);
    }
}