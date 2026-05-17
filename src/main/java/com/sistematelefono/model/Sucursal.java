package com.sistematelefono.model;

import jakarta.persistence.*;

@Entity
@Table(name = "sucursales")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false)
    private String nombre;

    private String direccion;
    private String telefono;
    private String ciudad;


    public Sucursal() {}

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public String getCiudad() { return ciudad; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String n) { this.nombre = n; }
    public void setDireccion(String d) { this.direccion = d; }
    public void setTelefono(String t) { this.telefono = t; }
    public void setCiudad(String c) { this.ciudad = c; }
}