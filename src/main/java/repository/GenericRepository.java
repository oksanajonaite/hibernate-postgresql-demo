package repository;

import model.Employee;
import model.Gift;
import model.Persistable;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class GenericRepository {

    public void save(Persistable object) {
        //tranzakcija apibrezia vieno ar daugiau veiksmu seka duomenu bazeje
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            //kazkoki veisma atlieku
            tx = session.beginTransaction(); //pradedam duombazes tranzakcija
            session.persist(object); //atliekame DB veiksma naudojant sesijos objekta
            tx.commit();

        } catch (Exception e) {
            //jei nutinka klaida, atlieku si veiksma
            tx.rollback();
        }
    }

    public <T> T findById (Long id, Class<T> clazz) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(clazz, id);
        }
    }

}
