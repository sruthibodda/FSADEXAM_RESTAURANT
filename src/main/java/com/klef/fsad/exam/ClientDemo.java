package com.klef.fsad.exam;

import org.hibernate.*;
import java.util.*;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Insert record
        Restaurant r1 = new Restaurant();
        r1.setName("Ocean View");
        r1.setDate(new Date());
        r1.setStatus("Open");
        session.save(r1);

        // Update using HQL with named parameters
        Query query = session.createQuery(
            "update Restaurant set name=:newName, status=:newStatus where id=:rid"
        );
        query.setParameter("newName", "Ocean View Deluxe");
        query.setParameter("newStatus", "Busy");
        query.setParameter("rid", r1.getId());

        int updated = query.executeUpdate();
        System.out.println("Rows updated: " + updated);

        tx.commit();
        session.close();
        factory.close();
    }
}
