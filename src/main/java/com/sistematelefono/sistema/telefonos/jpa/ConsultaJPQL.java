package com.sistematelefono.sistema.telefonos.jpa;

import com.sistematelefono.model.*;
import com.sistematelefono.util.HibernateUtil;
import org.hibernate.Session;
import java.util.List;

public class ConsultaJPQL {

    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // CONSULTA 1: Listar todos los clientes ordenados por nombre
            System.out.println("\n=== CONSULTA 1: Clientes ordenados por nombre ===");
            List<Cliente> clientes = session.createQuery(
                "SELECT c FROM Cliente c ORDER BY c.nombre ASC", Cliente.class)
                .getResultList();
            for (Cliente c : clientes) {
                System.out.println("Cliente: " + c.getNombre() + " | Telefono: " + c.getTelefono());
            }

            // CONSULTA 2: Facturas con total mayor a 500 con paginacion
            System.out.println("\n=== CONSULTA 2: Facturas con total mayor a $500 ===");
            List<Factura> facturas = session.createQuery(
                "SELECT f FROM Factura f WHERE f.total > 500 ORDER BY f.total DESC", Factura.class)
                .setFirstResult(0)
                .setMaxResults(5)
                .getResultList();
            for (Factura f : facturas) {
                System.out.println("Factura ID: " + f.getId() + 
                    " | Total: $" + f.getTotal() + 
                    " | Fecha: " + f.getFecha());
            }

            // CONSULTA 3: Empleados de una sucursal especifica
            System.out.println("\n=== CONSULTA 3: Empleados de Sucursal Norte ===");
            List<Empleado> empleados = session.createQuery(
                "SELECT e FROM Empleado e WHERE e.sucursal.nombre = :nombre", Empleado.class)
                .setParameter("nombre", "Sucursal Norte")
                .getResultList();
            for (Empleado e : empleados) {
                System.out.println("Empleado: " + e.getNombre() + 
                    " | Cargo: " + e.getCargo());
            }

            // CONSULTA 4: Facturas de un cliente especifico
            System.out.println("\n=== CONSULTA 4: Facturas del cliente Maria Gonzalez ===");
            List<Factura> facturasCliente = session.createQuery(
                "SELECT f FROM Factura f WHERE f.cliente.nombre = :nombre", Factura.class)
                .setParameter("nombre", "María González")
                .getResultList();
            for (Factura f : facturasCliente) {
                System.out.println("Factura: " + f.getDescripcion() + 
                    " | Total: $" + f.getTotal());
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
        HibernateUtil.shutdown();
    }
}