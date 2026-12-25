package com.stampvendor.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CustomerRequestDTO(

       @NotBlank(message = "Full name is required and cannot be blank")
       String fullNameMarathi,
       @NotBlank
       @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be a valid 10-digit Indian number")
       String mobileNumber,
       String address


) {
}
