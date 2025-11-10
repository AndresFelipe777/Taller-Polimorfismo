package Ejercicio1;

public class Empleado {
    protected String nombre;
    protected int identificacion;

    public Empleado(String nombre, int identificacion){
        this.nombre = nombre;
        this.identificacion = identificacion;
    }

    public String getNombre(){
        return nombre;
    }

    public int getIdentificacion(){
        return identificacion;
    }

    public double Salario(){
        return 1000000.0;
    }

    public String mostrarDatos(){
        return "Nombre: " + nombre + "\nIdentificación: " + identificacion +  "\nSalario: $" + Salario() + " COP";
    }
}



