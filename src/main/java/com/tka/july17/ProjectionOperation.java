package com.tka.july17;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;

public class ProjectionOperation {

	public static void main(String[] args) {
		
		Configuration config = new Configuration();

		config.configure();
		config.addAnnotatedClass(Player.class);

		SessionFactory sessionFactory = config.buildSessionFactory();

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		// Select * from player
		Criteria criteria = session.createCriteria(Player.class);

		//PropertyProjection property1 = Projections.property("pname");
		PropertyProjection property1 = Projections.property("runs");
		
		//Select pname from player;
		criteria.setProjection(property1);
		
		List<Integer> allruns = criteria.list();
		
		for(int runs : allruns) {
			System.out.println(runs);
		}


	}

}
