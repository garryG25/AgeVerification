package com.example.AgeVerification.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AgeVeri {

    @NotNull(message = "Please Enter age")
    @Min(value = 0 , message = "Age cannot be negative")
    @Max(value = 100, message = "Enter realistic age ")

    private Integer age;

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }
}

