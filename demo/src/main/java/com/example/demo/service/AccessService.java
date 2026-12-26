package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.model.SecureZone;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.SecureZoneRepository;

import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AccessService {

    // Constructor Injection
    private final EmployeeRepository employeeRepository;
    private final SecureZoneRepository secureZoneRepository;

    public AccessService(
            EmployeeRepository employeeRepository,
            SecureZoneRepository secureZoneRepository) {

        this.employeeRepository = employeeRepository;
        this.secureZoneRepository = secureZoneRepository;
    }

    // Create Employee
    public Employee createEmployee(Employee employee) {

        return employeeRepository.save(employee);
    }

    // Create Secure Zone
    public SecureZone createZone(SecureZone zone) {

        return secureZoneRepository.save(zone);
    }

    // Grant Zone Access
    public Employee grantZoneAccess(Long employeeId, Long zoneId) {

        // 1. Fetch Employee
        Optional<Employee> optionalEmployee =
                employeeRepository.findById(employeeId);

        if (optionalEmployee.isEmpty()) {
            throw new RuntimeException("Employee not found");
        }

        Employee employee = optionalEmployee.get();

        // 2. Fetch Secure Zone
        Optional<SecureZone> optionalZone =
                secureZoneRepository.findById(zoneId);

        if (optionalZone.isEmpty()) {
            throw new RuntimeException("Zone not found");
        }

        SecureZone zone = optionalZone.get();

        // 3. Grant Access
        employee.addZone(zone);

        // 4. Save updated Employee
        return employeeRepository.save(employee);
    }

    // Revoke Employee
    public void revokeEmployee(Long employeeId) {

        employeeRepository.deleteById(employeeId);
    }
}