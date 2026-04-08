package edu.edi.dows.proyect_name.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "permiso")
public class Permisos  permiso{

    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String entidad;
    private String operacion;

    public permisos(){}

    public permisos(String nombre, String entidad, String operacion){
        this.nombre = nombre;
        this.entidad = entidad;
        this.operacion = operacion;
    }

    public Long getId() {return id;}

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }
}
