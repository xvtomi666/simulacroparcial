public class Empresa {
    public void mostrarInformacion(Empleado empleado) {
        empleado.mostrarDatos();
    }

    public void ordenarPorSueldo(Empleado[] empleados) {
        for (int i = 0; i < empleados.length - 1; i++) {
            for (int j = 0; j < empleados.length - 1 - i; j++) {
                if (empleados[j].getSueldo() < empleados[j + 1].getSueldo()) {
                    Empleado aux = empleados[j];
                    empleados[j] = empleados[j + 1];
                    empleados[j + 1] = aux;
                }
            }
        }
    }
    public void buscarPorNombre(Empleado[] empleados, String nombre) {
        for (Empleado empleado : empleados) {
            if (empleado.getNombre().equalsIgnoreCase(nombre)) {
                mostrarInformacion(empleado);
                return;
            }
        }
    }
}
