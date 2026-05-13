package edu.upc.eetac.dsa.db.orm.model;

public class Usuario {

    private String nombre;
    private String password;
    private String correo;

    // 1. Constructor vacío (¡Obligatorio para que el ORM funcione!)
    public Usuario() {
    }

    // 2. Constructor normal para tus pruebas
    public Usuario(String nombre, String password, String correo) {
        this.nombre = nombre;
        this.password = password;
        this.correo = correo;
    }

    // 3. Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}