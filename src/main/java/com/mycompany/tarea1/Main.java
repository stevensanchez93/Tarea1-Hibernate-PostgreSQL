
package com.mycompany.tarea1;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        SistemaDAO dao = new SistemaDAO();

        try {
            System.out.println(" SISTEMA DE GESTION - CLARO ECUADOR");

            // CREAR DATOS DE PRUEBA UNA SOLA VEZ
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Transaction tx = session.beginTransaction();

                Long cantidad = session.createQuery(
                    "SELECT COUNT(s) FROM Servicio s", Long.class
                ).getSingleResult();

                if (cantidad == 0) {

                    Plan plan = new Plan(
                        "Plan Conectados",
                        new BigDecimal("25.00"), 30, 500
                    );

                    Plan plan2 = new Plan(
                        "Plan Premium",
                        new BigDecimal("40.00"), 60, 1000
                    );

                    Cliente c1 = new Cliente(
                        "0901234567", "Carlos Mendoza",
                        "carlos@gmail.com", "0991111111"
                    );

                    Cliente c2 = new Cliente(
                        "0907654321", "Maria Torres",
                        "maria@gmail.com", "0982222222"
                    );

                    session.persist(plan);
                    session.persist(plan2);
                    session.persist(c1);
                    session.persist(c2);

                    Servicio s1 = new Servicio(
                        "0991234567", "Movil", "ACTIVO",
                        LocalDate.now(), c1, plan
                    );

                    Servicio s2 = new Servicio(
                        "0987654321", "Movil", "ACTIVO",
                        LocalDate.now(), c2, plan2
                    );

                    session.persist(s1);
                    session.persist(s2);

                    Factura f1 = new Factura(
                        LocalDate.now(),
                        LocalDate.now().plusDays(30),
                        new BigDecimal("25.00"),
                        "PENDIENTE", s1
                    );

                    Factura f2 = new Factura(
                        LocalDate.now(),
                        LocalDate.now().plusDays(30),
                        new BigDecimal("40.00"),
                        "PENDIENTE", s2
                    );

                    session.persist(f1);
                    session.persist(f2);

                    Pago pago = new Pago(
                        LocalDate.now(),
                        new BigDecimal("10.00"),
                        "Tarjeta", f1
                    );

                    session.persist(pago);
                }

                tx.commit();
            }

            // CREATE
            System.out.println(" CREATE: REGISTRAR CLIENTE ");

            Cliente prueba = new Cliente(
                "0999999999",
                "Cliente Random",
                "random@gmail.com",
                "0999999999"
            );

            dao.crearCliente(prueba);

            // READ
            System.out.println(" READ: LISTAR CLIENTES ");

            List<Cliente> clientes = dao.listarClientes();

            for (Cliente c : clientes) {
                System.out.println(c);
            }

            // UPDATE
            System.out.println(" UPDATE: ACTUALIZAR CLIENTE ");

            List<Cliente> encontrados =
                dao.buscarClientes("Cliente Random");

            if (!encontrados.isEmpty()) {
                Long id = encontrados.get(0).getId();

                dao.actualizarCliente(
                    id, "nuevo@gmail.com"
                );

                // DELETE
                System.out.println(" DELETE: ELIMINAR CLIENTE ");
                dao.eliminarCliente(id);
            }

            // CONSULTA JPQL 1
            System.out.println(" JPQL 1: BUSCAR CLIENTES ");

            for (Cliente c : dao.buscarClientes("Carlos")) {
                System.out.println(c);
            }

            // CONSULTA JPQL 2
            System.out.println(" JPQL 2: SERVICIOS ACTIVOS ");

            for (Servicio s :
                    dao.buscarServiciosPorEstado("ACTIVO")) {
                System.out.println(
                    s.getNumero() + " - " + s.getEstado()
                );
            }

            // CONSULTA JPQL 3
            System.out.println(" JPQL 3: FACTURAS PAGINADAS ");

            List<Factura> facturas =
                dao.consultarFacturasPaginadas(
                    "PENDIENTE", 0, 5
                );

            for (Factura f : facturas) {
                System.out.println(
                    "Factura: " + f.getId()
                    + " | Total: " + f.getTotal()
                    + " | Estado: " + f.getEstado()
                );
            }

            System.out.println(" PRUEBAS FINALIZADAS");

        } catch (Exception e) {
            System.out.println("ERROR EN EL SISTEMA:");
            e.printStackTrace();

        } finally {
            HibernateUtil.getSessionFactory().close();
        }
    }
}
