package com.sistematelefono.model;

import jakarta.persistence.*;

@Entity
@Table(name = "facturas")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String fecha;

    private double total;
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    @ManyToOne
    @JoinColumn(name = "id_proveedor")
    private Proveedor proveedor;

    public Factura() {}

    public int getId() { return id; }
    public String getFecha() { return fecha; }
    public double getTotal() { return total; }
    public String getDescripcion() { return descripcion; }
    public Cliente getCliente() { return cliente; }
    public Empleado getEmpleado() { return empleado; }
    public Proveedor getProveedor() { return proveedor; }

    public void setId(int id) { this.id = id; }
    public void setFecha(String f) { this.fecha = f; }
    public void setTotal(double t) { this.total = t; }
    public void setDescripcion(String d) { this.descripcion = d; }
    public void setCliente(Cliente c) { this.cliente = c; }
    public void setEmpleado(Empleado e) { this.empleado = e; }
    public void setProveedor(Proveedor p) { this.proveedor = p; }
}