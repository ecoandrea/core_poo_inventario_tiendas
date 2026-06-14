package com;

import com.clases.ComputadoraPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion {

    public static void main(String[] args) {

        // Crear la tienda
        TiendaElectronica tienda = new TiendaElectronica();

        // Crear productos
        ComputadoraPortatil laptop1 = new ComputadoraPortatil(
                "Laptop Lenovo",
                799990.0,
                10,
                "Lenovo",
                "16 GB",
                "NUM12345"
        );

        Televisor tv1 = new Televisor(
                "Smart TV Samsung",
                139990.0,
                5,
                "32 pulgadas",
                "4K UHD"
        );

        // Agregar productos a la tienda
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(tv1);

        // Mostrar inventario
        tienda.mostrarProductos();

        // Realizar ventas
        tienda.realizarVenta("Laptop Lenovo", 2);
        tienda.realizarVenta("Smart TV Samsung", 1);

        // Mostrar inventario actualizado
        System.out.println("\nInventario después de las ventas:");
        tienda.mostrarProductos();
    }
}

