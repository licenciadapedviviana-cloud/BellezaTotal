package com.bellezatotal.modelo;

public class Joya {
    private int idJoya;
    private String nombre;
    private String descripcion;
    private double precio;
    private String imagen;

    public Joya() {}

    public Joya(int idJoya, String nombre, String descripcion, double precio, String imagen) {
        this.idJoya = idJoya;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagen = imagen;
    }

    // Getters y Setters
    public int getIdJoya() { return idJoya; }
    public void setIdJoya(int idJoya) { this.idJoya = idJoya; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
}