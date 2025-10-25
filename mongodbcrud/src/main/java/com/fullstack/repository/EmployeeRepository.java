package com.fullstack.repository;

import com.fullstack.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, Long>{

    Employee findByEmpEmailIdAndEmpPassword(String empEmailId, String empPassword);

    List<Employee> findByEmpName(String empName);

    List<Employee> findByEmpNameContainingIgnoreCase(String empName);
}
