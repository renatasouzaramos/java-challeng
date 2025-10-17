package com.java_challeng.controller;


import com.java_challeng.dto.EmployeeDto;
import com.java_challeng.model.EmployeeModel;
import com.java_challeng.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService svc;

    public EmployeeController(EmployeeService svc) {
        this.svc = svc;
    }

    @PostMapping
    public ResponseEntity<EmployeeModel> create(@RequestBody EmployeeDto dto) {
        return ResponseEntity.status(201).body(svc.create(dto));
    }

    @GetMapping
    public List<EmployeeModel> listAll() {
        return svc.listAll();
    }

    @GetMapping("/filtered")
    public List<EmployeeDto> listFiltered(
            @RequestParam(defaultValue = "30") int minAge,
            @RequestParam(defaultValue = "3000") double minSalary) {
        return svc.listFiltered(minAge, minSalary);
    }
}
