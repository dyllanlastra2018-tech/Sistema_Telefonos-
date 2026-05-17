package com.sistematelefono.model;

import jakarta.persistence.*;

@Entity
@Table(name = "proveedores")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String nombre;

    private String telefono;
    private String correo;
    private String direccion;
    private String empresa;

    public Proveedor() {}

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }
    public String getEmpresa() { return empresa; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String n) { this.nombre = n; }
    public void setTelefono(String t) { this.telefono = t; }
    public void setCorreo(String c) { this.correo = c; }
    public void setDireccion(String d) { this.direccion = d; }
    public void setEmpresa(String e) { this.empresa = e; }
}