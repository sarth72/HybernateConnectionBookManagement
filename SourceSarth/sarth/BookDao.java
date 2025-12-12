package sarth;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class BookDao {

	public boolean saveBook(Book b) {
		Transaction Ecity = null;
		try {
		Configuration india=new Configuration().configure("hebernate.cfg.xml");
		SessionFactory Karnataka=india.buildSessionFactory();
		
		Session Banglore = Karnataka.openSession();
		
		Ecity =Banglore.beginTransaction();
		
		Banglore.persist(b);
		
		
		Ecity.commit();
		Banglore.close();
		Karnataka.close();
		return true;
		}
		catch (Exception e) {
			return false;
		}
		
	}

	public ArrayList<Book> getAllBook() {
		Configuration cfg=new Configuration();
		cfg.configure("hebernate.cfg.xml");
		SessionFactory fac=cfg.buildSessionFactory();
		Session sess=fac.openSession();
		Transaction tx=sess.beginTransaction();
		
	   ArrayList<Book> list =(ArrayList<Book>) sess.createQuery("from Book",Book.class).list();
	   sess.close();
		return list;
	}

}
