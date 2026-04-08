package edu.edi.dows.proyect_name.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "colaboradores")
public class colaboradores{
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String correo;
    private String contraseña;
    private String nombre;
    private String apellido;
    private String telefono;
    private LocalDate fechaNacimiento;

    private rol rol;

    @ManyToMany
    @JoinTable(
            name = "id_rol"
    )


    public colaboradores(){}

    public colaboradores(String correo, String contraseña, String nombre, String apellido, String telefono, LocalDate fechaNacimiento, rol rol) {
        this.correo = correo;
        this.contraseña = contraseña;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.rol = rol;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public rol getRol() {
        return rol;
    }

    public void setRol(rol rol) {
        this.rol = rol;
    }
}
