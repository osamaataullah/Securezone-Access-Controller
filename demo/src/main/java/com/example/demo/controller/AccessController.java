package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.model.SecureZone;
import com.example.demo.service.AccessService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AccessController {

    private final AccessService accessService;

    // Constructor Injection
    public AccessController(AccessService accessService) {
        this.accessService = accessService;
    }

    // 1. Create a new Employee with RFID Card
    @PostMapping("/employees")
    public ResponseEntity<Employee> addEmployee(
            @RequestBody Employee employee) {

        return ResponseEntity.ok(
                accessService.createEmployee(employee)
        );
    }

    // 2. Create a new Secure Zone
    @PostMapping("/zones")
    public ResponseEntity<SecureZone> addZone(
            @RequestBody SecureZone zone) {

        return ResponseEntity.ok(
                accessService.createZone(zone)
        );
    }

    // 3. Grant Employee access to Secure Zone
    @PostMapping("/employees/{employeeId}/zones/{zoneId}")
    public ResponseEntity<Employee> grantAccess(
            @PathVariable("employeeId") Long employeeId,
            @PathVariable("zoneId") Long zoneId) {

        return ResponseEntity.ok(
                accessService.grantZoneAccess(employeeId, zoneId)
        );
    }

    // 4. Delete Employee
    @DeleteMapping("/employees/{employeeId}")
    public ResponseEntity<String> removeEmployee(
            @PathVariable("employeeId") Long employeeId) {

        accessService.revokeEmployee(employeeId);

        return ResponseEntity.ok(
                "Employee, their RFID Card, and zone mappings have been securely removed."
        );
    }
}