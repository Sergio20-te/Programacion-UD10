/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud10.colecciones;
import java.util.*;
/**
 *
 * @author Sergio
 */
public class A11 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> almacen = new TreeMap<>();
        int opcion, stock;
        String codProducto;

        do {
            Util.pintaMenu();
            opcion = Util.pideNumMenu(sc);
            switch (opcion) {
                case 0 -> System.out.println("Saliendo del programa...");
                
                case 1 -> {
                
                    System.out.println("Añadiendo un producto...");
                    codProducto = Util.pideCodigoProducto(sc);
                    
                    if (!almacen.containsKey(codProducto)) {
                        stock = Util.pideNumStock(sc);
                        almacen.put(codProducto, stock);
                    } else {
                        System.out.println("No se puede añadir, ya existe el código");
                    }
                }
                
                case 2 -> {
              
                    System.out.println("Borrando un producto...");
                    codProducto = Util.pideCodigoProducto(sc);
                    
                    if (almacen.containsKey(codProducto)) {
                        almacen.remove(codProducto);
                    } else {
                        System.out.println("No existe un producto con ese código");
                    }
                }
                
                case 3 -> {
             
                    System.out.println("Actualizando stock...");
                    codProducto = Util.pideCodigoProducto(sc);
                    
                    if (almacen.containsKey(codProducto)) {
                        stock = Util.pideNumStock(sc);
                        almacen.put(codProducto, stock);
                    } else {
                        System.out.println("No existe un producto con ese código");
                    }
                }
                
                case 4 -> {
         
                    System.out.println("\n=== LISTA DE EXISTENCIAS ===");
                    
                    if (almacen.isEmpty()) {
                        System.out.println("No hay productos en el almacén");
                    } else {
              
                        almacen.forEach((clave, valor) -> 
                            System.out.println(clave + " | " + valor + " unidades"));

                    }
                }
            }
        } while (opcion != 0);

        sc.close();
    }
}
