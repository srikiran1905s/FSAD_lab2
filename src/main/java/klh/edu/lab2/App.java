package klh.edu.lab2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class App 
{
    public static void main( String[] args )
    {
    	
        Product pr = new Product();
        
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();
        
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        
        pr.setName("bike");
        pr.setDescription("Ninja");
        pr.setPrice(570000.25);
        pr.setQuantity(1);
        session.persist(pr);
        tx.commit();
        
        session.close();
        factory.close();
    }
}