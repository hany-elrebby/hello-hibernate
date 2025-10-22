package com.hibernate;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateUtil {
    private static SessionFactory sessionFactory = null;

    static {
        try {
            Properties settings = new Properties();

            settings.put(Environment.URL, "jdbc:postgresql://localhost:5432/postgres");
            settings.put(Environment.USER, "postgres");
            settings.put(Environment.PASS, "postgres");
            settings.put(Environment.DIALECT, "org.hibernate.dialect.PostgreSQLDialect");

            settings.put(Environment.HBM2DDL_AUTO, "update");
            settings.put(Environment.SHOW_SQL, true);
            // Second Level Cache Settings
//            settings.put(Environment.USE_SECOND_LEVEL_CACHE, true);
//            settings.put(Environment.USE_QUERY_CACHE, true);
//            settings.put(Environment.CACHE_REGION_FACTORY, "org.hibernate.cache.jcache.internal.JCacheRegionFactory");
//
//            // JCache Provider and Manager
//            settings.put("hibernate.javax.cache.provider", "org.ehcache.jsr107.EhcacheCachingProvider");

            Configuration cfg = new Configuration();
            cfg.setProperties(settings);

            cfg.addAnnotatedClass(Employee.class);
            cfg.addAnnotatedClass(Student.class);
            cfg.addAnnotatedClass(Department.class);
            sessionFactory = cfg.buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExceptionInInitializerError("SessionFactory initialization failed!");
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

}
