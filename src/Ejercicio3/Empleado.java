
package Ejercicio3;

    public abstract class Empleado {

   
    public double calcularSueldo(Empleado x) {
        if (x instanceof EmpleadoPlanta) {
            return 100000.0;
        } else if (x instanceof EmpleadoTemporal) {
            return 600000.0;
        } else {
            return 0;
        }
    }
}

