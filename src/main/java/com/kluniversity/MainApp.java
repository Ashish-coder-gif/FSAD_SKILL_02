package com.kluniversity;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

    static SessionFactory factory = new Configuration()
            .configure("hibernate.cfg.xml")
            .addAnnotatedClass(Product.class)
            .buildSessionFactory();

    public static void main(String[] args) {

        System.out.println("=== INSERT PRODUCTS ===");
        insertProduct(new Product("Laptop", "Electronics", 55000.00, 10));
        insertProduct(new Product("Phone", "Electronics", 20000.00, 25));
        insertProduct(new Product("Tablet", "Electronics", 30000.00, 15));

        System.out.println("=== GET PRODUCT BY ID ===");
        getProduct(1);

        System.out.println("=== UPDATE PRODUCT PRICE ===");
        updateProduct(1, 52000.00);

        System.out.println("=== DELETE PRODUCT ===");
        deleteProduct(3);

        System.out.println("=== DONE ===");
        factory.close();
    }

    static void insertProduct(Product p) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(p);
        tx.commit();
        session.close();
        System.out.println("Inserted: " + p);
    }

    static void getProduct(int id) {
        Session session = factory.openSession();
        Product p = session.get(Product.class, id);
        session.close();
        System.out.println("Retrieved: " + p);
    }

    static void updateProduct(int id, double newPrice) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        Product p = session.get(Product.class, id);
        p.setPrice(newPrice);
        session.update(p);
        tx.commit();
        session.close();
        System.out.println("Updated product " + id + " price to " + newPrice);
    }

    static void deleteProduct(int id) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        Product p = session.get(Product.class, id);
        session.delete(p);
        tx.commit();
        session.close();
        System.out.println("Deleted product with id: " + id);
    }
}