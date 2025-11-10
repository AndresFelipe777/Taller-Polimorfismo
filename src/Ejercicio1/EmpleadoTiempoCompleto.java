package Ejercicio1;

public class EmpleadoTiempoCompleto extends Empleado {

    public EmpleadoTiempoCompleto(String nombre, int identificacion){
        super(nombre, identificacion);
    }

    @Override
    public double Salario(){
        return 1800.000;
    }
}



