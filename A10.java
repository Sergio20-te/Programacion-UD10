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
public class A10 {
    public static void main(String[] args) {
        Set <Socio> socios = new HashSet<>();
        socios.add(new Socio("111", "Raul"));
        socios.add(new Socio("333", "Marta"));
        socios.add(new Socio("111", "Pepe"));
        socios.add(new Socio("222", "Sandra"));

        System.out.println(socios);

        Set <Socio> arbolSocios = new TreeSet<>(socios);
        System.out.println(arbolSocios);

        List <Socio> listaSocios = new ArrayList<>(arbolSocios);
        System.out.println("El ganador del premio es: "+ listaSocios.get(1));
    }
}
