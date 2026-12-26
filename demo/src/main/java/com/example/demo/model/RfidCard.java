package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class RfidCard {

    // Primary Key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Unique and Not Null
    @Column(unique = true, nullable = false)
    private String cardNumber;

    private LocalDate issueDate;

    // No-args constructor required by JPA
    public RfidCard() {
    }

    // Parameterized constructor
    public RfidCard(String cardNumber, LocalDate issueDate) {
        this.cardNumber = cardNumber;
        this.issueDate = issueDate;
    }
}