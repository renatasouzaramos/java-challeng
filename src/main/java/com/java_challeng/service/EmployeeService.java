package com.java_challeng.service;


import com.java_challeng.dto.EmployeeDto;
import com.java_challeng.model.EmployeeModel;
import com.java_challeng.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public EmployeeModel create(EmployeeDto dto) {
        EmployeeModel e = new EmployeeModel(null, dto.getName(), dto.getAge(), dto.getSalary());
        return repo.save(e);
    }

    public List<EmployeeModel> listAll() {
        return repo.findAll();

    }

    public List<EmployeeDto> listFiltered(int minAge, double minSalary) {
        return repo.findAll().stream()
                .filter(e -> e.getAge() >= minAge && e.getSalary() >= minSalary)
                .map(e -> new EmployeeDto(e.getName(), e.getAge(), e.getSalary()))
                .collect(Collectors.toList());
    }
}

