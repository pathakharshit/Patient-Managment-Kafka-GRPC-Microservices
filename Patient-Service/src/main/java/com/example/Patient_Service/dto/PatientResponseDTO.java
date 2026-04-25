package com.example.Patient_Service.dto;

import lombok.Data;

@Data
public class PatientResponseDTO {
    private String id;
    private String email;
    private String name;
    private String address;
    private String dateOfBirth;
}
