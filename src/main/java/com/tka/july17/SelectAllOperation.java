package com.tka.july17;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class SelectAllOperation {

	public static void main(String[] args) {

		Configuration config = new Configuration();

		config.configure();
		config.addAnnotatedClass(Player.class);

		SessionFactory sessionFactory = config.buildSessionFactory();

		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		// Select * from player
		Criteria criteria = session.createCriteria(Player.class);
		
		//criteria.add(Restrictions.gt("runs", 6000));

		// Select * from player where pname like V%;

		//where clause with multiple conditions
		criteria.add(Restrictions.like("pname", "%t"));
		criteria.add(Restrictions.like("tname", "RCB"));
		
		List<Player> allplayers = criteria.list();

		for (Player player : allplayers) {
			System.out.println(player);
		}

	}

}
