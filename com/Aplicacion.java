package com;
import com.clases.*;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

        Televisor tv = new Televisor("Samsung Q LED", 300000, 2, "50 pulgadas", "4K");
        Televisor tv2 = new Televisor("Samsung", 200000, 3, "42 pulgadas", "Full HD");

        ComputadoraPortatil pc = new ComputadoraPortatil("Macbook Air",500000 , 2, "Apple", "8GB", "475438a");
        ComputadoraPortatil pc2 = new ComputadoraPortatil("Macbook Pro", 800000, 1, "Apple", "32GB", "234323b");

        //agregar productos al inventario

        tienda.agregarProducto(tv);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(pc);
        tienda.agregarProducto(pc2);

        //productos disponibles 
        System.out.println("Prod uctos disponibles: ");
        tienda.mostrarProductos();

        //ventas
        tienda.venta("Macbook Pro");
        tienda.venta("Samsung");
        tienda.venta("Macbook Air");
        tienda.venta("Samsung Q LED");

        //verificar que se actualice la cantidad de productos

        System.out.println("Inventario actualizado: ");
        tienda.mostrarProductos();

        //producto agotado
        tienda.venta("Macbook Pro");
    }
}
