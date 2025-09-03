package com.example.springboot_multi_env.service;

import com.example.springboot_multi_env.dto.EmployeeDto;
import com.example.springboot_multi_env.model.Employee;
import com.example.springboot_multi_env.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeDto> findAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeDto> employeeDtos = new ArrayList<>();
        employees.forEach(employee -> {
            EmployeeDto employeeDto = new EmployeeDto();
            employeeDto.setName(employee.getName());
            employeeDto.setSalary(employee.getSalary());
            employeeDtos.add(employeeDto);
        });
        return employeeDtos;
    }
}
