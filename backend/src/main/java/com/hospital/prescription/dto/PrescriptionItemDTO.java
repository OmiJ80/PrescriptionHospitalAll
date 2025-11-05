package com.hospital.prescription.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionItemDTO {
    private Long id;
    
    @NotNull(message = "Medicine is required")
    private Long medicineId;
    
    private String medicineName;
    
    @NotNull(message = "Dosage is required")
    private String dosage;
    
    @NotNull(message = "Frequency is required")
    private String frequency;
    
    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be positive")
    private Integer duration;
    
    private String instructions;
}