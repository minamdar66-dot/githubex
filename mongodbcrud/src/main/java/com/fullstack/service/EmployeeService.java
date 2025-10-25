package com.fullstack.service;

import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.model.Employee;
import com.fullstack.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService implements IEmoloyeeService {

    private final EmployeeRepository employeeRepository;


    @Override
    public Employee signUp(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public boolean signIn(String empEmailId, String empPassword) {

        boolean flag = false;

        Employee employee= employeeRepository.findByEmpEmailIdAndEmpPassword(empEmailId, empPassword);

        if (employee!=null){
            flag=true;
        }

        return flag;
    }

    @Override
    public List<Employee> saveAll(List<Employee> employees) {
        return List.of();
    }

    @Override
    public Optional<Employee> findById(long empId) {
        return Optional.ofNullable(employeeRepository.findById(empId).orElseThrow(() -> new RecordNotFoundException("Employee Does not exist")));
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee changeAddress(long empId, String empName) {
        return null;
    }

    @Override
    public List<Employee> findByName(String empName) {
        return employeeRepository.findByEmpName(empName);
    }

    @Override
    public Employee update(long empId, Employee employee) {
        Employee employee1 = findById(empId).get();
        employee1.setEmpName(employee.getEmpName());
        employee1.setEmpAddress(employee.getEmpAddress());
        employee1.setEmpContactNumber(employee.getEmpContactNumber());
        employee1.setEmpSalary(employee.getEmpSalary());
        employee1.setEmpEmailId(employee.getEmpEmailId());
        employee1.setEmpDOB(employee.getEmpDOB());
        employee1.setEmpPassword(employee.getEmpPassword());


        return employeeRepository.save(employee1);
    }

    @Override
    public void deleteById(long empId) {

        employeeRepository.deleteById(empId);
    }
}
