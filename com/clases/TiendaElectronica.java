package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica(){
        listaDeProductos = new ArrayList<>();
    }

    //metodo para agregar producto al inventario
    public void agregarProducto(ProductoElectrodomestico producto){
        listaDeProductos.add(producto);
    }

    //metodo para mostrar todos los productos disponibles
    public void mostrarProductos(){
        for (ProductoElectrodomestico p : listaDeProductos){
            p.mostrarInformacion();
        }
    }

    //metodo buscar producto por nombre
    public ProductoElectrodomestico buscarProducto(String nombre){
        for(ProductoElectrodomestico p : listaDeProductos){
            if(p.getNombre().equalsIgnoreCase(nombre)){
                return p;
            }
        }
        return null;
    }

    //metodo para realizar venta
    public void venta(String nombre){
        ProductoElectrodomestico producto = buscarProducto(nombre);

        if (producto != null){ //verifica que producto se encuentre en inventario
            if (producto.getCantidadDisponible() > 0){
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1); //reduce en 1 cant disponible
                System.out.println("venta exitosa: " + producto.getNombre());
            }else{
                System.out.println("Producto agotado");
            }
        }
    }
}
