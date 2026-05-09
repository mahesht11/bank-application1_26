package com.customer.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequest {

    @NotBlank(message = "First name is required")
    @Size(max = 80)
    private String firstName;
    @NotBlank(message = "last name is required")
    @Size(max = 80)
    private String lastName;
    @Email
    @NotBlank(message = "email is required")
    @Size(max = 80)
    private String email;
    @Pattern(regexp = "^\\+?[0-9. ()-]{7,25}$", message = "Phone number is invalid")
    private String phone;
    @NotBlank(message = "Address is required")
    @Size(max = 200)
    private String address;
    @NotBlank(message = "ExternalId is required")
    @Size(max = 80)
    private String externalId;
}
