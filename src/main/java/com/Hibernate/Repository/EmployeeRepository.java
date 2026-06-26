package com.Hibernate.Repository;

import com.Hibernate.Employee;

import java.util.List;

public interface EmployeeRepository {
    //create
    void save(Employee employee);
    //read
    Employee getEmployeeById(int id);
    List<Employee> getAllEmployees();
    //update
    void updateEmployee(Employee employee);
    //delete
    void deleteEmployee(int id);
}
