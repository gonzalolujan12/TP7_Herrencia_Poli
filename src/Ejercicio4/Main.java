
package Ejercicio4;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Inicializamos array 
        ArrayList<Animal> animales = new ArrayList<>();

        // Creamos y agregamos animales 
        Perro p1 = new Perro();
        Gato g1 = new Gato();
        Vaca v1 = new Vaca();

        animales.add(p1);
        animales.add(g1);
        animales.add(v1);

        // Recorremmos el array y llamamos al metodo 
        for (Animal a : animales) {
            a.hacerSonido();
        }

    }

}

