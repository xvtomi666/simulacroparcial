public class App {
    public static void main(String[] args) throws Exception {
        // empleado
        Empleado emp1 = new Empleado("Juan", 2500);
        Empleado emp2 = new Empleado("Fernado", 2400);
        // gerente
        Gerente ger1 = new Gerente("Tomas", 5000, "ventas");
        Gerente ger2 = new Gerente("Seba", 4000, "atencion al cliente");

        // desarrollador
        Desarrollador des1 = new Desarrollador("Mauri", 10, "Java");
        Desarrollador des2 = new Desarrollador("Jorge", 50, "C");

        Empresa empresa = new Empresa();

        empresa.mostrarInformacion(emp1);
        empresa.mostrarInformacion(emp2);

        System.out.println("-------------------");

        empresa.mostrarInformacion(ger1);
        empresa.mostrarInformacion(ger2);

        System.out.println("-------------------");

        empresa.mostrarInformacion(des1);
        empresa.mostrarInformacion(des2);
        // creo una lista de Empleado[] con el nombre empleado
        Empleado[] empleados = { emp1, emp2, ger1, ger2, des1, des2 };
        // de esa lista llamada empleado llamo al metodo ordenarPorSueldo de la clase
        // Empresa
        empresa.ordenarPorSueldo(empleados);
        // muestro los empleados ordenados por sueldo
        System.out.println("----- Empleados ordenados por sueldo -----");
        // recorro la lista empleados y muestro la informacion de cada empleado
        // La "e" en Empleado es una variable temporal que representa cada empleado en
        // el bucle
        // Se utiliza para llamar al metodo mostrarInformacion de la clase Empresa
        for (Empleado e : empleados) {
            // muestro la informacion de cada empleado
            empresa.mostrarInformacion(e);
        }
        
        // busco un empleado por nombre
        System.out.println("----- Buscando empleado por nombre-----");
        //teclee el nombre 
        empresa.buscarPorNombre(empleados, "mauri"); 

    }
}
