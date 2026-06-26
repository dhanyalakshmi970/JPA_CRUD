package com.Hibernate;

import com.Hibernate.Repository.EmployeeRepository;
import com.Hibernate.Repository.EmployeeRepositoryImpl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;


public class JPAMain {
    public static void main(String[] args){
        EmployeeRepository employeeRepository=new EmployeeRepositoryImpl();
        //read
        employeeRepository.getAllEmployees();
        employeeRepository.getEmployeeById(2);
        //create operatiion
        Employee employee=new Employee();
        employee.setEmp_id(15);
        employee.setEmp_name("dharanesh");
        employee.setCity("erode");
        employee.setSalary(200000);
        employee.setDate("2020-01-01");
        employee.setDepartment("it");
        employeeRepository.save(employee);
        //update
        Employee emp1=employeeRepository.getEmployeeById(10);
        emp1.setEmp_name("dodoo");
        employeeRepository.updateEmployee(emp1);

        //delete

        employeeRepository.deleteEmployee(6);
    }
}
