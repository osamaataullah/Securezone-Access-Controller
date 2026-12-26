package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Employee {

    // PRIMARY KEY
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String department;

    // ONE-TO-ONE RELATIONSHIP
    @OneToOne(
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @JoinColumn(
        name = "rfid_card_id",
        referencedColumnName = "id"
    )
    private RfidCard rfidCard;

    // MANY-TO-MANY RELATIONSHIP
    @ManyToMany
    @JoinTable(
        name = "employee_zones",
        joinColumns = @JoinColumn(name = "employee_id"),
        inverseJoinColumns = @JoinColumn(name = "zone_id")
    )
    private Set<SecureZone> allowedZones = new HashSet<>();

    // Helper method to assign a zone
    public void addZone(SecureZone zone) {
        this.allowedZones.add(zone);
    }

    // Constructor excluding auto-generated ID
    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }
}
