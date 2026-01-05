package com.hospital.prescription.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String patientId;
    private String firstName;
    private String lastName;
    private String gender;
    private LocalDate dateOfBirth;
    private Integer age;
    private String contactNumber;
    private String email;
    private String address;
    
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Prescription> prescriptions = new ArrayList<>();
    
    @PrePersist
    public void generatePatientId() {
        if (this.patientId == null || this.patientId.trim().isEmpty()) {
            // Generate patient ID as P followed by current timestamp or something
            this.patientId = "P" + System.currentTimeMillis();
        }
    }
    
    // Manual getter for Lombok build issues
    public Long getId() { return id; }
}