package repository;

import model.Employee;
import model.Gift;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class GiftRepository {

    public void save(Gift gift) {
        //tranzakcija apibrezia vieno ar daugiau veiksmu seka duomenu bazeje
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            //kazkoki veisma atlieku
            tx = session.beginTransaction(); //pradedam duombazes tranzakcija
            session.persist(gift); //atliekame DB veiksma naudojant sesijos objekta
            tx.commit();

        } catch (Exception e) {
            //jei nutinka klaida, atlieku si veiksma
            tx.rollback();
        }
    }

}
