package com.tiendamvc.gui;

import com.tiendamvc.base.*;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class TiendaModelo {
    private ArrayList<Accesores> listaAccesores;

    public TiendaModelo() { listaAccesores = new ArrayList<Accesores>(); }

    public ArrayList<Accesores> obtenerAccesores() { return listaAccesores; }


    //altaCoche
    public void altaProcesador(String serial, String marca,
                               String modelo, double precio, LocalDate
                                       fechaFabricacion, int nucleos) {
        Procesador nuevoProcesador = new Procesador(serial, marca, modelo, precio,
                fechaFabricacion, nucleos);
        listaAccesores.add(nuevoProcesador);
    }

    public void altaPlacaBase(String serial, String marca,
                              String modelo, double precio,
                              LocalDate fechaFabricacion, int socket) {
        PlacaBase nuevoPlacaBase = new PlacaBase(serial,
                marca, modelo, precio, fechaFabricacion, socket);
        listaAccesores.add(nuevoPlacaBase);
    }

    public void altaPantalla(String serial, String marca,
                             String modelo, double precio,
                             LocalDate fechaFabricacion, int pulgadas) {
        Pantalla nuevoPantalla = new Pantalla(serial, marca, modelo,
                precio, fechaFabricacion, pulgadas);
        listaAccesores.add(nuevoPantalla);
    }
    //existeSerial verificar
    public boolean existeSerial(String serial) {
        for (Accesores unAccesores : listaAccesores) {
            if (unAccesores.getSerial().equals(serial)) {
                return true;
            }
        }
        return false;
    }
//exportarXML
    public void exportarXML(File fichero) throws ParserConfigurationException, TransformerException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        //implementacion DOM -> web
        DOMImplementation dom = builder.getDOMImplementation();
        Document documento = dom.createDocument(null,"xml",null);

        //añado el nodo raiz (primera etiqueta)
        Element raiz = documento.createElement("Accesores");
        documento.getDocumentElement().appendChild(raiz);

        Element nodoAccesores=null;
        Element nodoDatos=null;
        Text texto=null;
        //voy a añadir una etiqueta dentro de ACCESORES
        //en funcion de si es coche o moto

        for (Accesores unAccesores : listaAccesores) {

            if (unAccesores instanceof Procesador){
                nodoAccesores = documento.createElement("Procesador");
            }
            else if (unAccesores instanceof PlacaBase){
                nodoAccesores = documento.createElement("PlacaBase");
            }
            else nodoAccesores = documento.createElement("Pantalla");

            raiz.appendChild(nodoAccesores);

            //dentro de la etiqueta vehiculo
            //tengo coche y moto
            //atributos comunes (matricula,marca,modelo,fechamatriculacion)

            nodoDatos=documento.createElement("serial");
            nodoAccesores.appendChild(nodoDatos);

            texto=documento.createTextNode(unAccesores.getSerial());
            nodoDatos.appendChild(texto);

            nodoDatos=documento.createElement("marca");
            nodoAccesores.appendChild(nodoDatos);

            texto=documento.createTextNode(unAccesores.getMarca());
            nodoDatos.appendChild(texto);

            nodoDatos=documento.createElement("modelo");
            nodoAccesores.appendChild(nodoDatos);

            texto=documento.createTextNode(unAccesores.getModelo());
            nodoDatos.appendChild(texto);

            nodoDatos=documento.createElement("precio");
            nodoAccesores.appendChild(nodoDatos);

            texto=documento.createTextNode(String.valueOf(unAccesores.getPrecio()));
            nodoDatos.appendChild(texto);

            nodoDatos=documento.createElement("fechaFabricacion");
            nodoAccesores.appendChild(nodoDatos);

            texto=documento.createTextNode(String.valueOf(unAccesores.getFechaFabricacion()));
            nodoDatos.appendChild(texto);

            if (unAccesores instanceof Procesador) {
                nodoDatos = documento.createElement("nucleos");
                nodoAccesores.appendChild(nodoDatos);

                texto=documento.createTextNode(String.valueOf(((Procesador) unAccesores).getNucleos()));
                nodoDatos.appendChild(texto);

            } else if (unAccesores instanceof PlacaBase) {
                nodoDatos = documento.createElement("socket");
                nodoAccesores.appendChild(nodoDatos);
                texto=documento.createTextNode(String.valueOf(((PlacaBase) unAccesores).getSocket()));
                nodoDatos.appendChild(texto);
            } else {
                nodoDatos = documento.createElement("pulgadas");
                nodoAccesores.appendChild(nodoDatos);
                texto=documento.createTextNode(String.valueOf(((Pantalla) unAccesores).getPulgadas()));
                nodoDatos.appendChild(texto);
            }
        }
        //guardo los datos en fichero
        Source source = new DOMSource(documento);
        Result result = new StreamResult(fichero);

        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.transform(source,result);

    }

    //importarXML

    public void importarXML(File fichero) throws ParserConfigurationException, IOException, SAXException {
        listaAccesores = new ArrayList<Accesores>();

        Procesador nuevoProcesador=null;
        PlacaBase nuevoPlacaBase=null;
        Pantalla nuevoPantalla=null;

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document documento = builder.parse(fichero);

        NodeList listaElementos = documento.getElementsByTagName("*");

        for (int i = 0; i < listaElementos.getLength(); i++) {
            Element nodoAccesores = (Element) listaElementos.item(i);

            if (nodoAccesores.getTagName().equals("Procesador")) {
                 nuevoProcesador = new Procesador();
                nuevoProcesador.setSerial(nodoAccesores.getChildNodes().item(0).getTextContent());
                nuevoProcesador.setMarca(nodoAccesores.getChildNodes().item(1).getTextContent());
                nuevoProcesador.setModelo(nodoAccesores.getChildNodes().item(2).getTextContent());
                nuevoProcesador.setPrecio(Double.parseDouble(nodoAccesores.getChildNodes().item(3).getTextContent()));
                nuevoProcesador.setFechaFabricacion(LocalDate.parse(nodoAccesores.getChildNodes().item(4).getTextContent()));
                nuevoProcesador.setNucleos(Integer.parseInt(nodoAccesores.getChildNodes().item(5).getTextContent()));
                listaAccesores.add(nuevoProcesador);
            } else if (nodoAccesores.getTagName().equals("PlacaBase")) {
                nuevoPlacaBase = new PlacaBase();
                nuevoPlacaBase.setSerial(nodoAccesores.getChildNodes().item(0).getTextContent());
                nuevoPlacaBase.setMarca(nodoAccesores.getChildNodes().item(1).getTextContent());
                nuevoPlacaBase.setModelo(nodoAccesores.getChildNodes().item(2).getTextContent());
                nuevoPlacaBase.setPrecio(Double.parseDouble(nodoAccesores.getChildNodes().item(3).getTextContent()));
                nuevoPlacaBase.setFechaFabricacion(LocalDate.parse(nodoAccesores.getChildNodes().item(4).getTextContent()));
                nuevoPlacaBase.setSocket(Integer.parseInt(nodoAccesores.getChildNodes().item(5).getTextContent()));
                listaAccesores.add(nuevoPlacaBase);
            } else if (nodoAccesores.getTagName().equals("Pantalla")) {
               nuevoPantalla = new Pantalla();
                nuevoPantalla.setSerial(nodoAccesores.getChildNodes().item(0).getTextContent());
                nuevoPantalla.setMarca(nodoAccesores.getChildNodes().item(1).getTextContent());
                nuevoPantalla.setModelo(nodoAccesores.getChildNodes().item(2).getTextContent());
                nuevoPantalla.setPrecio(Double.parseDouble(nodoAccesores.getChildNodes().item(3).getTextContent()));
                nuevoPantalla.setFechaFabricacion(LocalDate.parse(nodoAccesores.getChildNodes().item(4).getTextContent()));
                nuevoPantalla.setPulgadas(Integer.parseInt(nodoAccesores.getChildNodes().item(5).getTextContent()));
                listaAccesores.add(nuevoPantalla);
            }
        }
    }

    public Accesores buscarPorSerial(String serial) {
        return listaAccesores.stream().filter(a -> a.getSerial().equalsIgnoreCase(serial)).findFirst().orElse(null);
    }
}
