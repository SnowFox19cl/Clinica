/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Laboratorio
 */
public class Gato extends Mascota {
    //atributos
    private boolean desparasitado;
    //constructor heredado de mascota
    public Gato(boolean desparasitado, String nombre, int edad) {
        super(nombre, edad);
        this.desparasitado = desparasitado;
    }
    //getter
    public boolean isDesparasitado() {
        return desparasitado;
    }
    //setter
    public void setDesparasitado(boolean desparasitado) {
        this.desparasitado = desparasitado;
    }
    
    //metodos
    public String sonido(){
        return "MIAU";
    }
    public int costoAtencion(){
        if(this.desparasitado = true){
            return 12000;
        }else{
            return 8000;
        }
    }
    
    
    
    
    
    
}
