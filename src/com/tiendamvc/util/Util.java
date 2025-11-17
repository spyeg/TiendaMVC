package com.tiendamvc.util;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class Util {

    public static void mensajeError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static int mensajeConfirmation(String mensaje, String titulo){
        return JOptionPane.showConfirmDialog(null, mensaje, titulo, JOptionPane.YES_NO_OPTION);
    }

    public static JFileChooser crearSelectorFichero(File rutaDefecto, String tipoArchivo, String extension){
        JFileChooser selectFichero = new JFileChooser();
        if (rutaDefecto != null) selectFichero.setCurrentDirectory(rutaDefecto);
        if (extension != null) selectFichero.setFileFilter(new FileNameExtensionFilter(tipoArchivo, extension));
        return selectFichero;
    }
}
