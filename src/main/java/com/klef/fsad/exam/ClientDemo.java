package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // INSERT
        session.beginTransaction();

        Supplier s = new Supplier();
        s.setName("xyz");
        s.setDescription("Electronics Supplier");
        s.setDate(new Date());
        s.setStatus("Active");

        session.save(s);

        session.getTransaction().commit();
        System.out.println("Inserted Successfully");

        // UPDATE
        session.beginTransaction();

        Supplier sup = session.get(Supplier.class, s.getId());
        if (sup != null) {
            sup.setName("Updated Name");
            sup.setStatus("Inactive");
            session.update(sup);
            System.out.println("Updated Successfully");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}