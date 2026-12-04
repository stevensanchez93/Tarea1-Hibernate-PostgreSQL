package com.mycompany.tarea1;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure()
                    .addAnnotatedClass(Cliente.class)
                    .addAnnotatedClass(Plan.class)
                    .addAnnotatedClass(Servicio.class)
                    .addAnnotatedClass(Factura.class)
                    .addAnnotatedClass(Pago.class)
                    .buildSessionFactory();

        } catch (Throwable ex) {
            ex.printStackTrace();
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}

