package com.example.StudentDemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class StudentDAO {
    private SessionFactory sessionFactory;

    public StudentDAO() {
        sessionFactory = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    // INSERT
    public void save(Student p) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();

        session.persist(p);

        tx.commit();

        session.close();
    }

    // FIND ALL
    public List<Student> findAll() {

        Session session = getSession();

        List<Student> products =
                session.createQuery("from Student", Student.class)
                       .list();

        session.close();

        return products;
    }

    // FIND BY ID
    public Student findById(int id) {

        Session session = getSession();

        Student product =
                session.get(Student.class, id);

        session.close();

        return product;
    }

    // UPDATE
    public void update(Student p) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();

        session.merge(p);

        tx.commit();

        session.close();
    }

    // DELETE
    public void delete(int id) {

        Session session = getSession();

        Transaction tx = session.beginTransaction();

        Student product =
                session.get(Student.class, id);

        if (product != null) {
            session.remove(product);
        }

        tx.commit();

        session.close();
    }
}