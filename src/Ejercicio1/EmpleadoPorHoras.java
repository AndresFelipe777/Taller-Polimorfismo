package Ejercicio1;

public class EmpleadoPorHoras extends Empleado {

    public EmpleadoPorHoras(String nombre, int identificacion){
        super(nombre, identificacion);
    }

    @Override
    public double Salario(){
        return 900000.0;
    }
}


