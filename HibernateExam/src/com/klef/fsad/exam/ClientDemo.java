package com.klef.fsad.exam;

import java.lang.module.Configuration;
import java.security.Provider.Service;
import java.util.Date;
import java.util.List;

import javax.management.Query;

public class ClientDemo {

    private static SessionFactory factory;

    public static void main(String[] args) {

        // Build SessionFactory
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        System.out.println("=== Hibernate HQL Demo on Service Entity ===\n");

        // I. Insert records using persistent object
        insertRecords();

        // II. Update Name and Status based on ID using HQL with named parameters
        updateRecord(1, "Premium Web Design", "Completed");
        updateRecord(2, "Advanced SEO", "In Progress");

        // Display all records after updates
        displayAllRecords();

        factory.close();
    }

    // I. Insert Records using Persistent Object
    public static void insertRecords() {
        Session session = factory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // Creating Service objects (persistent objects)
            Service s1 = new Service("Web Design", new Date(), "Active", "Website UI/UX Design", 5000.0);
            Service s2 = new Service("SEO Optimization", new Date(), "Pending", "Search Engine Optimization", 3000.0);
            Service s3 = new Service("Cloud Hosting", new Date(), "Active", "AWS Cloud Hosting Service", 8000.0);
            Service s4 = new Service("App Development", new Date(), "Pending", "Mobile App Development", 12000.0);

            // Saving using persistent object (session.save)
            session.save(s1);
            session.save(s2);
            session.save(s3);
            session.save(s4);

            tx.commit();
            System.out.println(">>> Records Inserted Successfully using Persistent Objects <<<\n");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // II. Update Name and Status based on ID using HQL with Named Parameters
    public static void updateRecord(int serviceId, String newName, String newStatus) {
        Session session = factory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // HQL Update with Named Parameters
            String hql = "UPDATE Service s SET s.name = :serviceName, s.status = :serviceStatus " +
                         "WHERE s.id = :serviceId";

            Query query = session.createQuery(hql);
            query.setParameter("serviceName", newName);      // Named parameter
            query.setParameter("serviceStatus", newStatus);  // Named parameter
            query.setParameter("serviceId", serviceId);       // Named parameter

            int rowsAffected = query.executeUpdate();
            tx.commit();

            System.out.println(">>> Updated " + rowsAffected + " record(s) for Service ID: " + serviceId);
            System.out.println("    New Name: " + newName + " | New Status: " + newStatus + "\n");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // Display All Service Records using HQL
    public static void displayAllRecords() {
        Session session = factory.openSession();

        try {
            String hql = "FROM Service";
            Query<Service> query = session.createQuery(hql, Service.class);
            List<Service> services = query.list();

            System.out.println("=== All Service Records ===");
            for (Service s : services) {
                System.out.println(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
