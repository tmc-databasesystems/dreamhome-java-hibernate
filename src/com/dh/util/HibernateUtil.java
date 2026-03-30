package com.dh.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.dh.model.Branch;
import com.dh.model.Staff;

//
// Utility class that bootstraps Hibernate and provides access to a shared SessionFactory
//
public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
        	// Get username/password from environment variables
        	String username = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            if (username == null || password == null) {
                throw new IllegalStateException(
                    "Environment variables DB_USER and DB_PASSWORD must be set."
                );
            }
            
            // Load configuration and register entity classes
            return new Configuration()
                    .configure("hibernate.cfg.xml") 
                    .setProperty("hibernate.connection.username", username)
                    .setProperty("hibernate.connection.password", password)
                    .addAnnotatedClass(Branch.class)
                    .addAnnotatedClass(Staff.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}