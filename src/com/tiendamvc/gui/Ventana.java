package com.tiendamvc.gui;

import com.github.lgooddatepicker.components.DatePicker;
import com.tiendamvc.base.Accesores;

import javax.swing.*;

public class Ventana {
    private JPanel panel1;
    public JRadioButton procesadorRadioButton;
    public JRadioButton placaBaseRadioButton;
    public JRadioButton pantallaRadioButton;
    public JLabel serial;
    public JTextField serialTxt;
    public JLabel marca;
    public JTextField marcaTxt;
    public JLabel modelo;
    public JTextField modeloTxt;
    public JLabel precio;
    public JTextField precioTxt;

    public JLabel fechaFabricacion;
    public DatePicker fechaFabricacionDPicker;

    public JLabel pulgadas;
    public JTextField pulgadasTxt;

    public JLabel nucleos;
    public JTextField nucleosTxt;
    public JLabel socket;
    public JTextField socketTxt;


    public JButton nuevoButton;
    public JButton importarButton;
    public JButton exportarButton;
    public JButton buscarButton;
    public JTextField buscarTxt;
    public JList<Accesores> list1;









    public JFrame frame;
    public DefaultListModel<Accesores> dlmAccesores;

    public Ventana() {
        frame = new JFrame("TiendaPcMVC");
        frame.setContentPane(panel1);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

        initComponents();
    }

    public void initComponents() {
        dlmAccesores = new DefaultListModel<>();
        list1.setModel(dlmAccesores);
    }

}
