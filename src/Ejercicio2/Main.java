
package Ejercicio2;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Creamos un array vacio
        ArrayList<Figura> figuras = new ArrayList<>();
        
        // Creamos y añadimos 4 figuras al array
        Rectangulo r1 = new Rectangulo(3.0,  4.0, "Rectangulo 1");
        Rectangulo r2 = new Rectangulo(4.0,  6.0, "Rectangulo 2");
        Circulo c1 = new Circulo(15, "Circulo 1");
        Circulo c2 = new Circulo(20, "Circulo 2");
        
        figuras.add(r1);
        figuras.add(r2);
        figuras.add(c1);
        figuras.add(c2);
        
        // Recorremos el array y calcular area en cada figura
        for(Figura f : figuras){
            f.calcularArea();
        }
        
    }
    
}

