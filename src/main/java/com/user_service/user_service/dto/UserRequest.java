package com.user_service.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
    @NotBlank(message = "Name is Required")
            @Size(max = 100,message = "Name cannot  be exceed 100 characters")
    String name;


    @NotBlank(message = "Email is Required ")
    @Email(message = "please provide a valid email")
            @Size(max = 150,message = "Email is cannot exceed 150 character")
    public String email;
@NotBlank(message = "pls Enter your phone number")
    @Size(max = 20,message = "phone number can't be exceed 20 characters")
    String phone;


}
