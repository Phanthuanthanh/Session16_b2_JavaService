package com.example.b2.controller;

import com.example.b2.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();

        employees.add(Employee.builder().id(1L).fullName("Nguyễn Công Hưởng").salary(5000.0).build());
        employees.add(Employee.builder().id(2L).fullName("Phạm Tuấn Bình").salary(5000.0).build());
        employees.add(Employee.builder().id(3L).fullName("Phan Thuận Thành").salary(6000.0).build());

        return employees;
    }
}