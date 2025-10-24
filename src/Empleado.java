public class Empleado {
    public static Object mostrarDatos;
    public String nombre; 
    public double sueldo;

    public Empleado (String nombre, double sueldo) {
        this.nombre = nombre; 
        this.sueldo = sueldo; 
    }

    public Empleado(String nombre, int sueldo) {
        //TODO Auto-generated constructor stub
    }

    public void mostrarDatos(){
        System.out.println("Hola soy un empleado, me llamo " +nombre + " y mi sueldo es " +sueldo);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
    
}