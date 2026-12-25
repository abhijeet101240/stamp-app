package com.stampvendor.customer.dto;

import java.time.LocalDateTime;

public record CustomerResponseDTO(
        Long id,
        String fullNameMarathi,
        String mobileNumber,
        String address,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
}
