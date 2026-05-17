package com.sistematelefono.sistema.telefonos.jpa;

import com.sistematelefono.model.*;
import com.sistematelefono.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertarDatos {

    public static void main(String[] args) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            // Sucursal
            Sucursal sucursal = new Sucursal();
            sucursal.setNombre("Sucursal Norte");
            sucursal.setDireccion("Av. América N32-145");
            sucursal.setTelefono("0998765432");
            sucursal.setCiudad("Quito");
            session.persist(sucursal);

            // Empleado
            Empleado empleado = new Empleado();
            empleado.setNombre("Carlos Pérez");
            empleado.setCedula("1712345678");
            empleado.setCargo("Vendedor");
            empleado.setTelefono("0991234567");
            empleado.setSucursal(sucursal);
            session.persist(empleado);

            // Cliente
            Cliente cliente = new Cliente();
            cliente.setNombre("María González");
            cliente.setCedula("1798765432");
            cliente.setTelefono("0987654321");
            cliente.setCorreo("maria@gmail.com");
            cliente.setDireccion("Calle Quito 123");
            session.persist(cliente);

            // Proveedor
            Proveedor proveedor = new Proveedor();
            proveedor.setNombre("Samsung Ecuador");
            proveedor.setTelefono("0223456789");
            proveedor.setCorreo("samsung@ec.com");
            proveedor.setDireccion("Av. Amazonas 456");
            proveedor.setEmpresa("Samsung");
            session.persist(proveedor);

            // Factura
            Factura factura = new Factura();
            factura.setFecha("2026-05-16");
            factura.setTotal(899.99);
            factura.setDescripcion("Venta Galaxy S24");
            factura.setCliente(cliente);
            factura.setEmpleado(empleado);
            factura.setProveedor(proveedor);
            session.persist(factura);

            tx.commit();
            System.out.println("Datos insertados correctamente!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error: " + e.getMessage());
        }
        HibernateUtil.shutdown();
    }
}