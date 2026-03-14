package com.klu.skill3;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.hibernate.HibernateUtil;
import com.klu.hibernate.Product;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop","Electronics",70000,5));
        session.save(new Product("Mobile","Electronics",20000,10));
        session.save(new Product("Chair","Furniture",1500,20));
        session.save(new Product("Table","Furniture",3500,15));
        session.save(new Product("Mouse","Electronics",500,50));
        session.save(new Product("Keyboard","Electronics",800,30));
        session.save(new Product("Fan","Appliance",2500,12));

        tx.commit();
        session.close();
    }
}