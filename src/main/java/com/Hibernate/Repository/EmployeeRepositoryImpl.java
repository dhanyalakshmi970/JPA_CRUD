package com.Hibernate.Repository;

import com.Hibernate.Employee;
import com.Hibernate.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class EmployeeRepositoryImpl implements EmployeeRepository{

    @Override
    public void save(Employee employee) {
        EntityManager entityManager= JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction entityTransaction =entityManager.getTransaction();
        entityTransaction.begin();
        entityManager.persist(employee);
        entityTransaction.commit();
        entityManager.close();
    }

    @Override
    public Employee getEmployeeById(int id) {
        EntityManager entityManager=JPAUtil.getEntityManagerFactory().createEntityManager();
        Employee employee=entityManager.find(Employee.class,id);
        System.out.println(employee);
        return employee;
    }

    @Override
    public List<Employee> getAllEmployees() {
        EntityManager entityManager= JPAUtil.getEntityManagerFactory().createEntityManager();
        return entityManager.createQuery("from Employee",Employee.class).getResultList();
    }

    @Override
    public void updateEmployee(Employee employee) {
        EntityManager entityManager= JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction entityTransaction =entityManager.getTransaction();
        entityTransaction.begin();
        entityManager.merge(employee);
        entityTransaction.commit();
        entityManager.close();
    }

    @Override
    public void deleteEmployee(int id) {

        EntityManager entityManager= JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction entityTransaction =entityManager.getTransaction();
        entityTransaction.begin();
        Employee employee=entityManager.find(Employee.class,id);
        entityManager.remove(employee);
        entityTransaction.commit();
        entityManager.close();
    }
}
