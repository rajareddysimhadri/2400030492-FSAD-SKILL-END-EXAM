package com.klef.fsad.exam3;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Inventory inv = new Inventory("Mobile", "Samsung", new Date(), "Available");
        session.save(inv);

        tx.commit();
        session.close();

        System.out.println("Inserted Successfully");

        // DELETE
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        Inventory obj = session2.get(Inventory.class, 1);

        if (obj != null) {
            session2.delete(obj);
            System.out.println("Deleted Successfully");
        } else {
            System.out.println("Record Not Found");
        }

        tx2.commit();
        session2.close();
    }
}