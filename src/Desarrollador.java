public class Desarrollador extends Empleado {
    public String lenguaje;

    public Desarrollador(String nombre, double sueldo, String lenguaje) {
        super(nombre, sueldo);
        this.lenguaje = lenguaje;
    }

    public String getLenguaje() {
        return lenguaje;
    }

    public void setLenguaje(String lenguaje) {
        this.lenguaje = lenguaje;
    }


    //polimorfismo
    @Override
    public void mostrarDatos() {
        System.out.println("Hola soy un desarrollador, me llamo " + nombre + " mi sueldo es " + sueldo+ "y trabajo con el lenguaje " + lenguaje);

    }
}
