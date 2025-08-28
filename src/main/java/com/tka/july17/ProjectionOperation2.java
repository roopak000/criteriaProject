package com.tka.july17;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;
import org.hibernate.criterion.Restrictions;

public class ProjectionOperation2 {

public static void main(String[] args) {
		
		Configuration config = new Configuration();

		config.configure();
		config.addAnnotatedClass(Player.class);

		SessionFactory sessionFactory = config.buildSessionFactory();

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		// Select * from player
		Criteria criteria = session.createCriteria(Player.class);
		
		criteria.add(Restrictions.gt("runs", 1000));

		PropertyProjection property1 = Projections.property("pname");
		PropertyProjection property2 = Projections.property("runs");
		PropertyProjection property3 = Projections.property("wickets");
		
		ProjectionList projectionlist = Projections.projectionList();
		
		projectionlist.add(property1);
		projectionlist.add(property2);
		projectionlist.add(property3);
		
		//Select pname from player;
		criteria.setProjection(projectionlist);
		
		List<Object[]> list = criteria.list();
		
		for(Object[] obj : list) {
			System.out.println(obj[0]+ " : " +obj[1]+ " : " +obj[2]);
		}


	}

}
