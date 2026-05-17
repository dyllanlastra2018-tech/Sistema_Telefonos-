package com.sistematelefono.model;

import jakarta.persistence.*;

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String nombre;

    private String cedula;
    private String telefono;
    private String correo;
    private String direccion;


    public Cliente() {}

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String n) { this.nombre = n; }
    public void setCedula(String c) { this.cedula = c; }
    public void setTelefono(String t) { this.telefono = t; }
    public void setCorreo(String c) { this.correo = c; }
    public void setDireccion(String d) { this.direccion = d; }
}