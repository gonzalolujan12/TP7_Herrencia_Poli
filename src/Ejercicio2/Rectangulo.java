
package Ejercicio2;


public class Rectangulo extends Figura{ // Extendemos de figura
    // Atributos base y altura
    private double base;
    private double altura;

    // Constructos
    public Rectangulo(double base, double altura, String nombre) {
        super(nombre);
        this.base = base;
        this.altura = altura;
    }
    
    // Metodo para calcular area
    @Override
    public void calcularArea(){
        System.out.println("El area del rectangulo " + nombre + " es: " +  (base * altura));
    }
}