package com.sistematelefono.model;

import jakarta.persistence.*;

@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String nombre;

    private String cedula;
    private String cargo;
    private String telefono;

    @ManyToOne
    @JoinColumn(name = "id_sucursal")
    private Sucursal sucursal;


    public Empleado() {}

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getCargo() { return cargo; }
    public String getTelefono() { return telefono; }
    public Sucursal getSucursal() { return sucursal; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String n) { this.nombre = n; }
    public void setCedula(String c) { this.cedula = c; }
    public void setCargo(String c) { this.cargo = c; }
    public void setTelefono(String t) { this.telefono = t; }
    public void setSucursal(Sucursal s) { this.sucursal = s; }
}