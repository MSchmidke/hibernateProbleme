package demo;

import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.junit.jupiter.api.Test;

public class NullCollectionTest {

	@Test
	void testInsertWithMappedBy() throws Exception {
		var sf = new Configuration().configure()//
				.addAnnotatedClass(ContainerWithMappedBy.class)//
				.addAnnotatedClass(Item.class)//
				.buildSessionFactory();
		try (var session = sf.openStatelessSession()) {

			Transaction tx = session.beginTransaction();

			var g = new ContainerWithMappedBy();
			g.setId(2L);
			session.insert(g);

			tx.commit();

		}
	}

	@Test
	void testInsertWithoutBoth() throws Exception {
		var sf = new Configuration().configure()//
				.addAnnotatedClass(ContainerWithoutBoth.class)//
				.addAnnotatedClass(Item.class)//
				.buildSessionFactory();
		try (var session = sf.openStatelessSession()) {

			Transaction tx = session.beginTransaction();

			var g = new ContainerWithoutBoth();
			g.setId(2L);
			session.insert(g);

			tx.commit();

		}
	}

	@Test
	void testInsertWithJoinColumn() throws Exception {
		var sf = new Configuration().configure()//
				.addAnnotatedClass(ContainerWithJoinColumn.class)//
				.addAnnotatedClass(Item.class)//
				.buildSessionFactory();
		try (var session = sf.openStatelessSession()) {

			Transaction tx = session.beginTransaction();

			var g = new ContainerWithJoinColumn();
			g.setId(2L);
			session.insert(g);

			tx.commit();

		}
	}
}
