package com.dh.app;

import com.dh.model.Staff;
import com.dh.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class TestHibernate {

	public static void main(String[] args) {
        // Start a session
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // Query all Staff records and print out the details
            List<Staff> staffList = session.createQuery("FROM Staff", Staff.class).list();

            for (Staff staff : staffList) {
                System.out.println(
                    "StaffNo: " + staff.getStaffNo() +
                    ", Name: " + staff.getFName() + " " + staff.getLName() +
                    ", BranchNo: " + staff.getBranch().getBranchNo() +
                    ", City: " + staff.getBranch().getCity()
                );
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        // Shutdown Hibernate
        HibernateUtil.shutdown();
    }

}
