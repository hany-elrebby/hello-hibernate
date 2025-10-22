package com.hibernate;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EmployeeDao {

    public List<Employee> hasSalary(double salary) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        CriteriaBuilder crBuilder = session.getCriteriaBuilder();
        CriteriaQuery<Employee> crQuery = crBuilder.createQuery(Employee.class);
        Root<Employee> root = crQuery.from(Employee.class);

        crQuery.select(root).where(crBuilder.gt(root.get("salary"), 1000));

        Query<Employee> query = session.createQuery(crQuery);
        return query.getResultList();
    }

    public void save(Employee employee) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(employee);
        tx.commit();
    }

    public void update(Employee employee) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(employee);
        tx.commit();
    }


    public void deleteById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(session.get(Employee.class, id));
        tx.commit();
    }


    public void delete(Employee employee) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(employee);
        tx.commit();
    }
}
