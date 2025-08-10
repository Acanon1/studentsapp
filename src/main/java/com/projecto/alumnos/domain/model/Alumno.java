package com.projecto.alumnos.domain.model;

public class Alumno {

    private String Id;
    private String Nombre;
    private String Apellido;
    private Estado Estado;
    private Integer edad;

    public enum Estado {ACTIVO, INACTIVO}

    public Alumno(String id, String nombre, String apellido, Estado estado, Integer edad) {
        Id = id;
        Nombre = nombre;
        Apellido = apellido;
        Estado = estado;
        this.edad = edad;
    }
    public String getId() {
        return Id;
    }
    public void setId(String id) {
        Id = id;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public String getApellido() {
        return Apellido;
    }
    public void setApellido(String apellido) {
        Apellido = apellido;
    }
    public Estado getEstado() {
        return Estado;
    }
    public void setEstado(Estado estado) {
        Estado = estado;
    }

    public Integer getEdad() {
        return edad;
    }
    public void setEdad(Integer edad) {
        this.edad = edad;
    }

}


