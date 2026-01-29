package com.humanresourses.app_resourse_human.domain.ports;

import java.util.List;
import java.util.Optional;

import com.humanresourses.app_resourse_human.domain.model.Employee;

public interface EmployeeRepositoryPort {
    
    List<Employee> findAll();

    Optional<Employee> findById(Integer id);

    Employee save(Employee employee);

    Optional<Employee> update(Integer id, Employee employee);

    boolean deleteById(Integer id);
}
