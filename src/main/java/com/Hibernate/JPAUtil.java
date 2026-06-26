package com.Hibernate;
import javax.persistence.Persistence;

import javax.persistence.EntityManagerFactory;

public class JPAUtil {
    private static final EntityManagerFactory entityManagerFactory =Persistence
            .createEntityManagerFactory("employee-pu");

    public static EntityManagerFactory getEntityManagerFactory(){
        return entityManagerFactory;
    }
}
