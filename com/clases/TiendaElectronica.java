
package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {

    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica() {
        this.listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }

    public void mostrarProductos() {
        System.out.println("\nINVENTARIO DE LA TIENDA");
        if (listaDeProductos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            for (ProductoElectrodomestico producto : listaDeProductos) {
                producto.mostrarInformacion();
                System.out.println("---------------------------------------------");
            }
        }
    }

    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        System.out.println("Producto \"" + nombre + "\" no encontrado en el inventario.");
        return null;
    }

    public void realizarVenta(String nombre, int cantidad) {
        ProductoElectrodomestico producto = buscarProducto(nombre);
        if (producto != null) {
            if (producto.getCantidadDisponible() == 0) {
                System.out.println("Producto agotado");
            } else if (producto.getCantidadDisponible() < cantidad) {
                System.out.println("Stock insuficiente para \"" + nombre + "\". Disponible: "
                        + producto.getCantidadDisponible() + ", solicitado: " + cantidad);
            } else {
                producto.setCantidadDisponible(producto.getCantidadDisponible() - cantidad);
                System.out.println("Venta realizada: " + cantidad + " unidad(es) de \"" + nombre
                        + "\". Stock restante: " + producto.getCantidadDisponible());
            }
        }
    }
}