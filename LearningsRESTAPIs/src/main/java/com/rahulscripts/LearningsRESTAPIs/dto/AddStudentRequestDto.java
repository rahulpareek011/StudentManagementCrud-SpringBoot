package com.rahulscripts.LearningsRESTAPIs.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AddStudentRequestDto {
    @NotBlank(message = "Name should not be blank")
    @Size(min = 3,max = 30, message = "Name should be of length 3 to 30 Characters")
    private String name;

    @Email
    @NotBlank(message = "Email should not be blank")
    private String email;
}
