package com.clases;

public class Televisor extends ProductoElectrodomestico {
    private String tamanoPantalla;
    private String resolucion;

    public Televisor(String nombre, double precio, int cantidadDisponible, String tamanoPantalla, String resolucion){
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println(tamanoPantalla);
        System.out.println(resolucion);
    }
}
