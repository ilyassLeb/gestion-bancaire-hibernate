package isga.ma.demoHibG2;



import org.hibernate.Session;
import org.hibernate.Transaction;

import isga.ma.demoHibG2.entities.Client;
import isga.ma.demoHibG2.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Client c1 = new Client(
                "Lebanne",
                "ILYASS",
                "Rabat",
                "0600345678"
        );

        session.save(c1);

        tx.commit();
        session.close();

        System.out.println(" Client inséré avec succès !");
    }
}
