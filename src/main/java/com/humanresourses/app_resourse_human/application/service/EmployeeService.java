package com.humanresourses.app_resourse_human.application.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.humanresourses.app_resourse_human.domain.model.Employee;
import com.humanresourses.app_resourse_human.domain.ports.EmployeeRepositoryPort;

@Service
public class EmployeeService {

    private final EmployeeRepositoryPort repository;

    public EmployeeService(EmployeeRepositoryPort repository){
        this.repository = repository;
    }

    public List<Employee> findAll(){
        return repository.findAll();
    }


    public Employee save(Employee employee){
        return repository.save(employee);
    }


    public Optional<Employee> update(Integer id, Employee employee){
        return repository.update(id, employee);
    }

    public boolean delete(Integer id){
        return repository.deleteById(id);
    }
}
