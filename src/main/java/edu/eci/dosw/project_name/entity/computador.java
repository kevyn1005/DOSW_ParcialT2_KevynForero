package edu.edi.dows.proyect_name.entity;

import jakarta.persistence.*;
import java.util.list;

@Entity
@Table(name = "computador")
public class colaboradores{
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serial;
    private String marca;
    private integer numero;
    private Boolean ocupado;
    private colaboradores colaboradores;

    @ManyToMany
    @JoinTable(
            name = "computador_periferico",
            joinColumns = @JoinColumns(name = "id_computador"),
            inverseJoinColumns = @JoinColumn(name = "id_perifico")
    )
    public computador(){}

    public computador(Long id, String serial, String marca, Integer numero, Boolean ocupado,colaboradores colaboradores){
        this.id = id;
        this.serial = serial;
        this.marca = marca;
        this.numero = numero;
        this.ocupado = ocupado;
        this.colaboradores = colaboradores;

    }

    public int cantidadPerifericos(){
        return perifericos == null ?0 : perifericos.size();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public integer getNumero() {
        return numero;
    }

    public void setNumero(integer numero) {
        this.numero = numero;
    }

    public Boolean getOcupado() {
        return ocupado;
    }

    public void setOcupado(Boolean ocupado) {
        this.ocupado = ocupado;
    }

    public edu.edi.dows.proyect_name.entity.colaboradores getColaboradores() {
        return colaboradores;
    }

    public void setColaboradores(edu.edi.dows.proyect_name.entity.colaboradores colaboradores) {
        this.colaboradores = colaboradores;
    }
}



