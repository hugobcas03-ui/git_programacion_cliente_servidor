/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fidelitas.java.clase01;

/**
 *
 * @author hugob
 */
public class Persona {
    //Los atributos deben ser creados de forma private y si se necesitan
    //deben ser utilizados con metodos de acceso getters y setters por seguridad
    
    //Atributos
    private int idPersona;
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private int edad;
    
    
    //Metodos de acceso para que los atributos puedan ser accedidos 

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Persona{" + "idPersona=" + idPersona +
                ", nombre=" + nombre +
                ", primerApellido=" + primerApellido +
                ", segundoApellido=" + segundoApellido +
                ", edad=" + edad + '}';
        
    }
    
    
    
  
}
