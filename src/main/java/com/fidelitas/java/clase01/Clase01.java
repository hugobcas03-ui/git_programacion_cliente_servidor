/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.fidelitas.java.clase01;

/**
 *
 * @author hugob
 */
public class Clase01 {

    public static void main(String[] args) {
      
        String estadio = "Santiago Bernabeu";
        
        Equipo equipo1 = new Equipo ("Real Madrid", "Madrid", 1902, estadio, 36);
        
        Equipo equipo2 = new Equipo ("FC Barcelon", "Barcelon", 1899, "Camp Nou");
        
        //sout tab para que se escriba lo de abajo 
        System.out.println("Cantidad Titulos Equipo1:");
        System.out.println(equipo1.getCantidadTitulos());
        
        System.out.println("Cantidad Titulos Equipo1: "+ equipo1.getCantidadTitulos());
        
        equipo2.setCantidadTitulos(26);
        System.out.println("Cantidad Titulos Equipo2:");
        System.out.println(equipo2.getCantidadTitulos());
        
        
        System.out.println(equipo1.toString());
        System.out.println(equipo2);
        
        
    }
}
