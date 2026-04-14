package com.example.session08_it210_bai2.model.dto;

import jakarta.validation.constraints.*;

public class EmployeeDto {

    @NotNull(message = "Tuổi không được để trống")
    private Integer age;
    @Min(value = 18, message = "Tuổi phải > 18")
    @Max(value = 60, message = "Tuổi phải < 60")
    @NotBlank(message = "Email không được để trống")
    private String email;

    public EmployeeDto() {}

    public EmployeeDto(Integer age, String email) {
        this.age = age;
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}