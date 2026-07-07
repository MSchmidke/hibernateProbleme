package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.hibernate.Interceptor;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.type.Type;
import org.junit.jupiter.api.Test;

public class InterceptorTest {

	@Test
	void testOnLoad() throws Exception {
		I interceptor = new I();
		var sf = new Configuration().configure()//
				.addAnnotatedClass(Item.class)//
				.setInterceptor(interceptor)//
				.buildSessionFactory();
		try (var session = sf.openStatelessSession()) {

			Transaction tx = session.beginTransaction();

			var g = new Item();
			g.setId(2L);
			g.setName("hallo");
			session.insert(g);

			tx.commit();

		}
		try (var session = sf.withStatelessOptions().interceptor(interceptor).open()) {

			Transaction tx = session.beginTransaction();
			var q = session.createQuery("from Item", Item.class);
			var l = q.list();
			assertEquals(1, l.size());
			assertEquals(1, interceptor.wascalled, "Intercepteur nicht gerufen.");
			tx.commit();

		}
	}

	class I implements Interceptor {
		int wascalled = 0;

		@Override
		public boolean onLoad(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
			System.out.println(Arrays.toString(state));
			wascalled++;
			return false;
		}

	}
}
