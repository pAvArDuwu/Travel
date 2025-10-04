package com.example.travel;

public class Duenho {
    private int id_dueno;
    private String nombre;
    private String apellido;
    private int carnet_identidad;
    private String telefono;
    private String correo;
    private boolean estado; // solo lógica interna

    public int getId_dueno() {
        return id_dueno;
    }

    public void setId_dueno(int id_dueno) {
        this.id_dueno = id_dueno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCarnet_identidad() {
        return carnet_identidad;
    }

    public void setCarnet_identidad(int carnet_identidad) {
        this.carnet_identidad = carnet_identidad;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Duenho(int id_dueno, String nombre, String apellido, int carnet_identidad, String telefono, String correo, boolean estado) {
        this.id_dueno = id_dueno;
        this.nombre = nombre;
        this.apellido = apellido;
        this.carnet_identidad = carnet_identidad;
        this.telefono = telefono;
        this.correo = correo;
        this.estado = estado;
    }
}
