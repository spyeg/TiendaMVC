package com.tiendamvc.base;

import java.time.LocalDate;

public class PlacaBase extends Accesores {

    private int socket;

    public PlacaBase() {
    }

    public PlacaBase(String serial, String marca, String modelo, double precio, LocalDate fechaFabricacion, int socket) {
        super(serial, marca, modelo, precio, fechaFabricacion);
        this.socket = socket;
    }

    public int getSocket() {
        return socket;
    }

    public void setSocket(int socket) {
        this.socket = socket;
    }

    @Override
    public String toString() {
        return "PlacaBase:" + getSerial() + " " + getMarca() + " " + getModelo();
    }
}
