package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertProduct {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop","Electronics",50000,10));
        session.save(new Product("Mouse","Accessories",800,25));
        session.save(new Product("Keyboard","Accessories",1200,15));
        session.save(new Product("Monitor","Electronics",15000,8));
        session.save(new Product("Printer","Electronics",7000,5));

        tx.commit();
        session.close();

        System.out.println("Inserted Successfully");
    }
}