/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Laboratorio
 */
public class Mascota {
    //atributos
    private String nombre;
    private int edad;
    //constructor
    public Mascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    //getters
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    //setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }

    
    
}
