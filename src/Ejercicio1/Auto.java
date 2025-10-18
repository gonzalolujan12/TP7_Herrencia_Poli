
package Ejercicio1;


public class Auto extends Vehiculo { // Extendemos de la clase vehiculo
    // Declaramos el metodo para auto
    private final int cantidadDePuertas;
   

    // Creamos el constructor 
    public Auto(int cantidadDePuertas, String marca, String modelo) {
        super(marca, modelo);
        this.cantidadDePuertas = cantidadDePuertas;
    }

    // Metodo mostrarInfo
    @Override
    public void mostrarInfo(){
        System.out.println("Modelo: " + modelo+ " ,marca: " + marca+ ", cantidad de puertas: " + cantidadDePuertas);
    
    }

   }  

