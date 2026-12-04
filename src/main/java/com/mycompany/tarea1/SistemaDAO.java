package com.mycompany.tarea1;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class SistemaDAO {

    // CREATE: registrar cliente
    public void crearCliente(Cliente cliente) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(cliente);
            tx.commit();
            System.out.println("Cliente registrado correctamente.");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // READ: consultar todos los clientes
    public List<Cliente> listarClientes() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Cliente c ORDER BY c.id", Cliente.class
            ).getResultList();
        }
    }

    // UPDATE: actualizar correo del cliente
    public void actualizarCliente(Long id, String nuevoCorreo) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Cliente cliente = session.get(Cliente.class, id);

            if (cliente != null) {
                cliente.setCorreo(nuevoCorreo);
                System.out.println("Cliente actualizado correctamente.");
            } else {
                System.out.println("Cliente no encontrado.");
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // DELETE: eliminar cliente
    public void eliminarCliente(Long id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Cliente cliente = session.get(Cliente.class, id);

            if (cliente != null) {
                session.remove(cliente);
                System.out.println("Cliente eliminado correctamente.");
            } else {
                System.out.println("Cliente no encontrado.");
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // JPQL 1: buscar clientes por nombre
    public List<Cliente> buscarClientes(String nombre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Cliente c WHERE LOWER(c.nombre) LIKE LOWER(:nombre) ORDER BY c.nombre",
                    Cliente.class
            )
            .setParameter("nombre", "%" + nombre + "%")
            .getResultList();
        }
    }

    // JPQL 2: consultar servicios por estado
    public List<Servicio> buscarServiciosPorEstado(String estado) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Servicio s WHERE s.estado = :estado ORDER BY s.fechaContratacion DESC",
                    Servicio.class
            )
            .setParameter("estado", estado)
            .getResultList();
        }
    }

    // JPQL 3: filtrar, ordenar y paginar facturas
    public List<Factura> consultarFacturasPaginadas(
            String estado, int pagina, int tamanio) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Factura f WHERE f.estado = :estado ORDER BY f.total DESC",
                    Factura.class
            )
            .setParameter("estado", estado)
            .setFirstResult(pagina * tamanio)
            .setMaxResults(tamanio)
            .getResultList();
        }
    }
}
