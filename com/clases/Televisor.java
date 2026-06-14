package com.clases;

public class Televisor extends ProductoElectrodomestico {
    private String tamanoPantalla;
    private String resolucion;


    public  Televisor (String nombre, Double precio, int cantidadDisponible, String tamanoPantalla,  String resolucion ) {
    super (nombre, precio, cantidadDisponible);
    this.tamanoPantalla= tamanoPantalla;
    this.resolucion = resolucion;
    
    }


    public String getTamanoPantalla() {
        return tamanoPantalla;
    }


    public void setTamanoPantalla(String tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }


    public String getResolucion() {
        return resolucion;
    }


    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }


    @Override
    public void  mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tamaño de Pantalla: "+ tamanoPantalla + "Resolución: " + resolucion);
    }
   


}


