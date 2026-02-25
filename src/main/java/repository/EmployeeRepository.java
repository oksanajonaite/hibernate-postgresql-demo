package repository;


import model.Employee;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

/**
 * Klase atsakinga uz veiksmus su duomenu baze. Nesvarbu kokia.
 */
public class EmployeeRepository {

    public void save(Employee employee) {
        //tranzakcija apibrezia vieno ar daugiau veiksmu seka duomenu bazeje
        Transaction tx = null;

        try (Session  session = HibernateUtil.getSessionFactory().openSession()) {
            //kazkoki veisma atlieku
            tx = session.beginTransaction(); //pradedam duombazes tranzakcija
            session.persist(employee); //atliekame DB veiksma naudojant sesijos objekta
            tx.commit();

        } catch (Exception e) {
            //jei nutinka klaida, atlieku si veiksma, atsuku iki pradinio tasko
            tx.rollback();
        }
    }

    public Employee findById (Long id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Employee.class, id);
        }
    }

    public List<Employee> findAll() {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery ("FROM Employee", Employee.class).list();
        }
    }

    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Employee employee = session.get(Employee.class, id);
            if (employee != null) {
                session.remove(employee);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    public List<Employee> search(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Employee e WHERE LOWER(e.fullName) LIKE LOWER(:keyword) OR LOWER(e.email) LIKE LOWER(:keyword)",
                    Employee.class
            ).setParameter("keyword", "%" + keyword + "%").list();
        }
    }

    public void update(Employee employee) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(employee);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

}
