package edu.edi.dows.proyect_name.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rol")
public class rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    public rol)(){}

    puplic rol(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() { return id; }
    public void setId(long id) {this.id = id; }

    public String getNombre() { return nombre; }
    public  void setNombre(String nombre) {this.nombre = nombre;}
}

