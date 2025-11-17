package com.tiendamvc;

import com.tiendamvc.gui.TiendaControlador;
import com.tiendamvc.gui.Ventana;
import com.tiendamvc.gui.TiendaModelo;

public class Main {
    public static void main(String[] args) {
        Ventana vista = new Ventana();
        TiendaModelo modelo = new TiendaModelo();
        TiendaControlador controlador = new TiendaControlador(vista, modelo);
    }
}
