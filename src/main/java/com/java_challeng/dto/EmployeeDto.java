package com.java_challeng.dto;


import lombok.Getter;

@Getter
public class EmployeeDto {
    private String name;
    private int age;
    private double salary;

    public EmployeeDto() {} // Necessário para desserialização JSON

    public EmployeeDto(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

}


