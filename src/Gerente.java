public class Gerente extends Empleado {
    private String departamento;

    public Gerente(String nombre, double sueldo, String departamento) {
        super(nombre, sueldo);
        this.departamento = departamento;
    }


    
    public String getDepartamento() {
        return departamento;
    }
    
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    @Override 
    public void mostrarDatos() {
        System.out.println("Hola soy un gerente, me llamo " + nombre + ", mi sueldo es " + sueldo + " y mi departamento es " + departamento);
    }


}
