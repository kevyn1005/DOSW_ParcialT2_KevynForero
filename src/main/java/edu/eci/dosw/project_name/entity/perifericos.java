package edu.edi.dows.proyect_name.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "periferico")
public class periferico{
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private tipoperiferico tipo;
    private String nombre;
    private Boolean inalambrico;
    private colaboradores colaboradores;

    @ManyToMany
    @JoinTable(
            name = "id_colaborador"
    )
    private periferico(){}

    public periferico(Long id, tipoperiferico tipo, String nombre, Boolean inalambrico, colaboradores colaboradores){
        this.id = id;
        this.tipo = tipo;
        this.nombre = nombre;
        this.inalambrico = inalambrico;
        this.colaboradores = colaboradores;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public tipoperiferico getTipo() {
        return tipo;
    }

    public void setTipo(tipoperiferico tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getInalambrico() {
        return inalambrico;
    }

    public void setInalambrico(Boolean inalambrico) {
        this.inalambrico = inalambrico;
    }

    public colaboradores getColaboradores() {
        return colaboradores;
    }

    public void setColaboradores(colaboradores colaboradores) {
        this.colaboradores = colaboradores;
    }

}