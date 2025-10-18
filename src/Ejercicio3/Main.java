
package Ejercicio3;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Inicializamos un array 
        ArrayList<Empleado> empleados = new ArrayList<>();
        
        // Creamos empleados y los agregamos al array
        EmpleadoPlanta x1 = new EmpleadoPlanta();
        EmpleadoPlanta x2 = new EmpleadoPlanta();
        EmpleadoTemporal x3 = new EmpleadoTemporal();
        EmpleadoTemporal x4 = new EmpleadoTemporal();
        
        empleados.add(x1);
        empleados.add(x2);
        empleados.add(x3);
        empleados.add(x4);
        
        int i = 0;
        // Recorremos el array y llamamos al  metodo para calcular sueldo
        for(Empleado e : empleados) {
           System.out.println("El empleado " + i + " cobra: " + e.calcularSueldo(e));
            i++; 
        }
    }
    
}
