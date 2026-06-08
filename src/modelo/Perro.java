/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


/**
 *
 * @author Laboratorio
 */
public class Perro extends Mascota {
    
    //atributos
    private boolean vacunaAntirrabica;
   
    //constructor heredado de mascota
    public Perro(boolean vacunaAntirrabica, String nombre, int edad) {
        super(nombre, edad);
        this.vacunaAntirrabica = vacunaAntirrabica;
    }
    //GETTER
    public boolean isVacunaAntirrabica() {
        return vacunaAntirrabica;
    }
    //SETTER
    public void setVacunaAntirrabica(boolean vacunaAntirrabica) {
        this.vacunaAntirrabica = vacunaAntirrabica;
    }
    //metodo
    public String sonido(){
      return ("GUAU");
    }
    public int costoAtencion(){
     
        if (this.vacunaAntirrabica =true){
            return 15000;
        }else{
            return 10000;
        }             
    }
    
   
    
    
    
    
}
