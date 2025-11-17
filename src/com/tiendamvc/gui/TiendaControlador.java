package com.tiendamvc.gui;

import com.github.lgooddatepicker.components.DatePicker;
import com.tiendamvc.base.*;
import com.tiendamvc.util.Util;
import org.xml.sax.SAXException;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import java.awt.event.*;
import java.io.*;
import java.util.Properties;

import static java.lang.Integer.parseInt;

public class TiendaControlador implements ActionListener, ListSelectionListener, WindowListener {

    private Ventana vista;
    private TiendaModelo modelo;
    private File ultimaRutaExportada;

    public TiendaControlador(Ventana vista, TiendaModelo modelo) {
        this.vista = vista;
        this.modelo = modelo;

        try {
            cargarDatosConfiguracion();
        } catch (IOException e) {
            System.out.println("No existe fichero de configuracion");
        }
        //listener al arrancar el controlador
        addActionListener(this);
        addWindowListener(this);
        addListSelectionListener(this);
    }

    private boolean hayCamposVacios() {
        if(vista.serialTxt.getText().isEmpty() ||
                vista.marcaTxt.getText().isEmpty() ||
                vista.modeloTxt.getText().isEmpty() ||
                vista.precioTxt.getText().isEmpty() ||
                vista.fechaFabricacionDPicker.getText().isEmpty()) {

            return true;
        }
        return false;
    }

    private void limpiarCampos() {
        vista.serialTxt.setText(null);
        vista.marcaTxt.setText(null);
        vista.modeloTxt.setText(null);
        vista.precioTxt.setText(null);
        vista.fechaFabricacionDPicker.setDate(null);
        vista.nucleosTxt.setText(null);
        vista.socketTxt.setText(null);
        vista.pulgadasTxt.setText(null);
    }
     //listener botones
    private void addActionListener(ActionListener listener) {
        vista.nuevoButton.addActionListener(listener);
        vista.importarButton.addActionListener(listener);
        vista.exportarButton.addActionListener(listener);
        vista.buscarButton.addActionListener(listener);
        vista.procesadorRadioButton.addActionListener(listener);
        vista.placaBaseRadioButton.addActionListener(listener);
        vista.pantallaRadioButton.addActionListener(listener);
    }
    //listener ventana (boton cerrar)
    private void addWindowListener(WindowListener listener) {
        vista.frame.addWindowListener(listener);
    }
    //listener de la lista
    private void addListSelectionListener(ListSelectionListener listener) {
        vista.list1.addListSelectionListener(listener);
    }

    public void refrescar() {
        vista.dlmAccesores.clear();
        //modelo.obtenerAccesores -> contiene la lista de Accesores
        for (Accesores unAccesores : modelo.obtenerAccesores()) {
            vista.dlmAccesores.addElement(unAccesores);
        }
    }

    private void cargarDatosConfiguracion() throws IOException {
        Properties configuracion = new Properties();
        configuracion.load(new FileReader("archivo.conf"));
        ultimaRutaExportada = new File(configuracion.getProperty("ultimaRutaExportada"));
    }

    private void actualizarDatosConfiguracion(File ultimaRutaExportada) {
        this.ultimaRutaExportada = ultimaRutaExportada;
    }

    private void guardarConfiguracion() throws IOException {
        Properties configuracion = new Properties();
        configuracion.setProperty("ultimaRutaExportada"
                ,ultimaRutaExportada.getAbsolutePath());
        configuracion.store(new PrintWriter("archivo.conf"),
                "Datos configuracion accesorios");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        switch (cmd) {
            case "Nuevo":
                if (hayCamposVacios()) {
                    Util.mensajeError("Faltan campos obligatorios" +
                            "\nSerial\nMarca\nModelo\nFechaFabricacion\nNucleos\nSocket\nPulgadas" +
                            "\n" + vista.serialTxt.getText());
                    break;
                }
                if (modelo.existeSerial(vista.serialTxt.getText())) {
                    Util.mensajeError("Ya existe un Accesorio con este serial" +
                            "\n" + vista.serialTxt.getText());
                    break;
                }

                if (vista.procesadorRadioButton.isSelected()) {
                    modelo.altaProcesador(
                            vista.serialTxt.getText(),
                            vista.marcaTxt.getText(),
                            vista.modeloTxt.getText(),
                            Double.parseDouble(vista.precioTxt.getText()),
                            vista.fechaFabricacionDPicker.getDate(),
                            parseInt(vista.nucleosTxt.getText())
                    );
                } else if (vista.placaBaseRadioButton.isSelected()) {
                    modelo.altaPlacaBase(
                            vista.serialTxt.getText(),
                            vista.marcaTxt.getText(),
                            vista.modeloTxt.getText(),
                            Double.parseDouble(vista.precioTxt.getText()),
                            vista.fechaFabricacionDPicker.getDate(),
                            parseInt(vista.socketTxt.getText())
                    );
                } else {
                    modelo.altaPantalla(
                            vista.serialTxt.getText(),
                            vista.marcaTxt.getText(),
                            vista.modeloTxt.getText(),
                            Double.parseDouble(vista.precioTxt.getText()),
                            vista.fechaFabricacionDPicker.getDate(),
                            parseInt(vista.pulgadasTxt.getText())
                    );
                }
                limpiarCampos();
                refrescar();
                break;

            case "Importar":
                JFileChooser selectorFichero = Util.crearSelectorFichero(ultimaRutaExportada,
                        "Archivos XML", "xml");
                int opt = selectorFichero.showOpenDialog(null);
                if (opt == JFileChooser.APPROVE_OPTION) {
                    try {
                        modelo.importarXML(selectorFichero.getSelectedFile());
                    } catch (ParserConfigurationException ex) {
                        ex.printStackTrace();
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    } catch (SAXException ex) {
                        ex.printStackTrace();
                    }
                    refrescar();
                }
                break;

            case "Exportar":
                JFileChooser selectorFichero2 = Util.crearSelectorFichero(ultimaRutaExportada, "Archivos XML", "xml");
                int opt2 = selectorFichero2.showSaveDialog(null);
                if (opt2 == JFileChooser.APPROVE_OPTION) {
                    try {
                        modelo.exportarXML(selectorFichero2.getSelectedFile());
                    } catch (ParserConfigurationException ex) {
                        ex.printStackTrace();
                    } catch (TransformerException ex) {
                        ex.printStackTrace();
                    }
                }
                break;

            case "Buscar":
                String serial = vista.buscarTxt.getText();
                Accesores encontrado = modelo.buscarPorSerial(serial);
                if (encontrado != null) {
                    vista.dlmAccesores.clear();
                    vista.dlmAccesores.addElement(encontrado);
                } else {
                    Util.mensajeError("No se encontró accesorio con serial: " + serial);
                }
                break;

            case "Procesador":
                vista.nucleosTxt.setText("nucleos");
                break;
            case "PlacaBase":
                vista.socketTxt.setText("socket");
                break;
            case "Pantalla":
                vista.pulgadasTxt.setText("pulgadas");
                break;
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        int resp = Util.mensajeConfirmation("¿Desea cerrar la ventana?", "Salir");
        if (resp == JOptionPane.OK_OPTION) {
            try {
                guardarConfiguracion();
                System.exit(0);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) {
            Accesores accesoresSeleccionado = vista.list1.getSelectedValue();
            vista.serialTxt.setText(accesoresSeleccionado.getSerial());
            vista.marcaTxt.setText(accesoresSeleccionado.getMarca());
            vista.modeloTxt.setText(accesoresSeleccionado.getModelo());
            vista.precioTxt.setText(String.valueOf(accesoresSeleccionado.getPrecio()));
            vista.fechaFabricacionDPicker.setDate(accesoresSeleccionado.getFechaFabricacion());
            if (accesoresSeleccionado instanceof Procesador) {
                vista.procesadorRadioButton.doClick();
                vista.nucleosTxt.setText(String.valueOf(((Procesador) accesoresSeleccionado).getNucleos()));
            } else if (accesoresSeleccionado instanceof PlacaBase) {
                vista.placaBaseRadioButton.doClick();
                vista.socketTxt.setText(String.valueOf(((PlacaBase) accesoresSeleccionado).getSocket()));
            } else {
                vista.pantallaRadioButton.doClick();
                vista.pulgadasTxt.setText(String.valueOf(((Pantalla) accesoresSeleccionado).getPulgadas()));
            }
        }
    }

    @Override public void windowOpened(WindowEvent e) {}
    @Override public void windowClosed(WindowEvent e) {}
    @Override public void windowIconified(WindowEvent e) {}
    @Override public void windowDeiconified(WindowEvent e) {}
    @Override public void windowActivated(WindowEvent e) {}
    @Override public void windowDeactivated(WindowEvent e) {}
}
