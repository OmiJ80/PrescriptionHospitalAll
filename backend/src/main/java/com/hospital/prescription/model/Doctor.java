package com.hospital.prescription.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "doctors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String specialization;
    private String registrationNumber;
    private String contactNumber;
    private String email;
    
    @OneToMany(mappedBy = "doctor")
    private List<Prescription> prescriptions = new ArrayList<>();
    
    // Manual getter for Lombok build issues
    public Long getId() { return id; }
}