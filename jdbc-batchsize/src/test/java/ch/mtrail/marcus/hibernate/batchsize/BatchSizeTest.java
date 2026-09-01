package ch.mtrail.marcus.hibernate.batchsize;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.hibernate.SessionFactory;
import org.hibernate.StatelessSession;
import org.hibernate.cfg.Configuration;
import org.hibernate.internal.StatelessSessionImpl;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class BatchSizeTest {

	private static SessionFactory sessionFactory;

	@BeforeAll
	static void before() {
		Configuration configuration = new Configuration();
		configuration.setProperty("hibernate.connection.driver_class", "org.h2.Driver");
		configuration.setProperty("hibernate.connection.url", "jdbc:h2:mem:batchsize-test;DB_CLOSE_DELAY=-1");
		configuration.setProperty("hibernate.connection.username", "sa");
		configuration.setProperty("hibernate.connection.password", "");
		configuration.setProperty("hibernate.hbm2ddl.auto", "create-drop");
		configuration.addAnnotatedClass(SimpleEntity.class);
		sessionFactory = configuration.buildSessionFactory();
	}

	@AfterAll
	static void after() {
		sessionFactory.close();
	}

	private void insertEntity(StatelessSession session, int id) {
		var e1 = new SimpleEntity();
		e1.setId(id);
		session.insert(e1);
	}

	@Test
	void testWithoutBatchsize() {
		try (var session = sessionFactory.openStatelessSession()) {
			var t = session.beginTransaction();

			insertEntity(session, 1);

			var e2 = session.get(SimpleEntity.class, 1);
			assertNotNull(e2);

			t.commit();
		}
	}

	@Test
	void testWithBatchsize() {
		try (var session = sessionFactory.openStatelessSession()) {
			session.setJdbcBatchSize(20);

			var t = session.beginTransaction();

			insertEntity(session, 2);

			var e2 = session.get(SimpleEntity.class, 2);
			assertNotNull(e2);

			t.commit();
		}
	}

	@Test
	void testWithBatchsizeAndFlush() {
		try (var session = sessionFactory.openStatelessSession()) {
			session.setJdbcBatchSize(20);

			var t = session.beginTransaction();

			insertEntity(session, 3);

			((StatelessSessionImpl) session).flushBeforeTransactionCompletion();

			var e2 = session.get(SimpleEntity.class, 3);
			assertNotNull(e2);

			t.commit();
		}
	}

}