package com.tiendamvc.base;

import java.time.LocalDate;

public class Procesador extends Accesores {

    private int nucleos;

    public Procesador() {
    }

    public Procesador(String serial, String marca, String modelo, double precio, LocalDate fechaFabricacion, int nucleos) {
        super(serial, marca, modelo, precio, fechaFabricacion);
        this.nucleos = nucleos;
    }

    public int getNucleos() {
        return nucleos;
    }

    public void setNucleos(int nucleos) {
        this.nucleos = nucleos;
    }

    @Override
    public String toString() {
        return "Procesador:" + getSerial() + " " + getMarca() + " " + getModelo();
    }
}
