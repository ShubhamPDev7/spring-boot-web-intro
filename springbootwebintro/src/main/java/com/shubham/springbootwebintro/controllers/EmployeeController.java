package com.shubham.springbootwebintro.controllers;


import com.shubham.springbootwebintro.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    @GetMapping(path = "/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId) {
        return new EmployeeDTO(employeeId, "Shubham", "shubham@gmail.com", 22, LocalDate.of(2026,1,14), true);
    }

    @GetMapping
    public String getAllEmployees(@RequestParam(required = false) Integer age) {
        if(age != null) {
            return "Returning employees with age: "+age;
        }
        return "Returning all employees";
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee) {

        inputEmployee.setId(123L);
        return inputEmployee;

    }

}
