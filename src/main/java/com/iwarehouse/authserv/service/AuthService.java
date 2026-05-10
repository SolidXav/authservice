package com.iwarehouse.authserv.service;

import com.iwarehouse.authserv.dto.RegisterRequest;
import com.iwarehouse.authserv.entity.Employee;
import com.iwarehouse.authserv.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public String registerEmployee(RegisterRequest request){
        if(employeeRepository.findByEid(request.getEid()).isPresent()){
            throw new RuntimeException("Employee already exists");
        }
        Employee employee = new Employee();
        employee.setEid(request.getEid());
        employee.setPassword(passwordEncoder.encode(request.getPassword()));
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setRole(request.getRole());
        employeeRepository.save(employee);
        return "pomyślnie dodano";
    }
}
