package com.tiendamvc.base;

import java.time.LocalDate;

public class Pantalla extends Accesores {

    private int pulgadas;

    public Pantalla() {
    }

    public Pantalla(String serial, String marca, String modelo, double precio, LocalDate fechaFabricacion, int pulgadas) {
        super(serial, marca, modelo, precio, fechaFabricacion);
        this.pulgadas = pulgadas;
    }

    public int getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(int pulgadas) {
        this.pulgadas = pulgadas;
    }

    @Override
    public String toString() {
        return "Pantalla:" + getSerial() + " " + getMarca() + " " + getModelo();
    }
}
