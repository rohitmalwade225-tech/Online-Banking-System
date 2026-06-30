package com.onlinebanking.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationDto {
    private String fullName;
    private String email;
    private String mobileNumber;
    private String username;
    private String password;
    private String confirmPassword;
    private String aadhaarNumber;
    private String panNumber;
    private String gender;
    private String dateOfBirth;
    private String address;
    private String city;
    private String state;
    private String pincode;
}
