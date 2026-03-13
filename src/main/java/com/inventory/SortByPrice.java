package com.inventory;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class SortByPrice {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery("from Product order by price asc", Product.class);

        List<Product> list = q.list();

        for(Product p : list) {
            System.out.println(p.getName()+" "+p.getPrice());
        }

        session.close();
    }
}