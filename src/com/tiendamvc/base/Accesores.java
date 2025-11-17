package com.tiendamvc.base;

import java.time.LocalDate;

public class Accesores {

    public String serial;
    public String marca;
    public String modelo;
    public double precio;
    public LocalDate fechaFabricacion;

    public Accesores() {
    }

    public Accesores(String serial, String marca, String modelo, double precio, LocalDate fechaFabricacion) {
        this.serial = serial;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.fechaFabricacion = fechaFabricacion;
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

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public LocalDate getFechaFabricacion() {
        return fechaFabricacion;
    }

    public void setFechaFabricacion(LocalDate fechaFabricacion) {
        this.fechaFabricacion = fechaFabricacion;
    }


}

