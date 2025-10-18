
package Ejercicio2;


public class Circulo extends Figura{
    // Atributo radio
    private double radio;

    // Contructor
    public Circulo(double radio, String nombre) {
        super(nombre);
        this.radio = radio;
    }
    
    // Metodo caluclar area
    @Override
    public void calcularArea(){
        System.out.println("El area del cirulo " + nombre + " es: " +  (radio *  3.14));
    }
}

