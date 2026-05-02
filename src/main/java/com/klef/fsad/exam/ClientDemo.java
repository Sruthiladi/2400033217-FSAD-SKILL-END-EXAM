package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {
	public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure("hibernate.cfg.xml")
        		.buildSessionFactory();
        Session s = sf.openSession();
        Transaction tx = s.beginTransaction();
        Payment p1 = new Payment();
        p1.setId(1);
        p1.setName("Sruthi");
        p1.setDate("2/05/26");
        p1.setStatus("SUCCESS");

        s.save(p1);
   
        int result  = s.createQuery("delete from Payment where id = :pid")
        		.setParameter("pid", p1.getId()).executeUpdate();
        

        System.out.println("Deleted rows: " + result);

        tx.commit();
        s.close();
        sf.close();
    }
}
