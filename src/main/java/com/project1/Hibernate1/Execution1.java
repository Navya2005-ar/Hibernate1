package com.project1.Hibernate1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Execution1 {

	public static void main(String[] args) {
		User u1=new User();
		u1.setUid(101);
		u1.setuName("Jackie");
		u1.setuDept("Computers");
		u1.setuSalary(600000.88);
		u1.setuPhno(12344556676L);
		
		Configuration cfg=new Configuration();
		cfg.configure("com\\project1\\Hibernate1\\hibernate.cfg.xml");
		cfg.addAnnotatedClass(User.class);
		cfg.buildSessionFactory();
		SessionFactory sf=cfg.buildSessionFactory();
		Session ses=sf.openSession();
		Transaction tx=ses.beginTransaction();
		ses.save(u1);
		tx.commit();
		ses.clear();
		sf.close();

	}

}
