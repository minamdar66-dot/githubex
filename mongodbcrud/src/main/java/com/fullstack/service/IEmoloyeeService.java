package com.fullstack.service;

import com.fullstack.model.Employee;

import java.util.List;
import java.util.Optional;

public interface IEmoloyeeService {

    Employee signUp(Employee employee);

    boolean signIn(String empEmailId, String empPassword);

    List<Employee> saveAll(List<Employee> employees);

    Optional<Employee> findById(long empId);

    List<Employee> findAll();

    Employee changeAddress(long empId, String empName);

    List<Employee> findByName(String empName);

    Employee update(long empId, Employee employee);

    void deleteById(long empId);








}
