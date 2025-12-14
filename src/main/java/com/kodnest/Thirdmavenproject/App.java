package com.kodnest.Thirdmavenproject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
       Session session = factory.openSession();
       
       Transaction transaction = session.beginTransaction();
       
       Student obj = session.get(Student.class,1);
       if(obj!=null) {
    	   session.remove(obj);
    	   System.out.println("Student deleted successfully");
       
       }
       else {
    	   System.out.println("student doesnot exist");
       }
       transaction.commit();
       session.close();
       factory.close();
    }
}