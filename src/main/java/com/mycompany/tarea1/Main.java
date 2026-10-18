

package com.mycompany.tarea1;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {

    public static void main(String[] args) {

        // CREA AL ESTUDIANTE
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Estudiante estudiante = new Estudiante(
                "Juan Perez",
                "Ingenieria de Software"
        );

        session.persist(estudiante);

        transaction.commit();
        session.close();

        System.out.println("Estudiante creado: " + estudiante);

        // LEE AL ESTUDIANTE
        session = HibernateUtil.getSessionFactory().openSession();

        Estudiante encontrado = session.find(
                Estudiante.class,
                estudiante.getId()
        );

        System.out.println("Estudiante encontrado: " + encontrado);

        session.close();

        // ACTUALIZA AL ESTUDIANTE
        session = HibernateUtil.getSessionFactory().openSession();
        transaction = session.beginTransaction();

        encontrado.setCarrera("Ingenieria de Sistemas");

        session.merge(encontrado);

        transaction.commit();
        session.close();

        System.out.println("Estudiante actualizado");

        // BORRA AL ESTUDIANTE
        session = HibernateUtil.getSessionFactory().openSession();
        transaction = session.beginTransaction();

        session.remove(encontrado);

        transaction.commit();
        session.close();

        System.out.println("Estudiante eliminado");

        HibernateUtil.getSessionFactory().close();
    }
}

