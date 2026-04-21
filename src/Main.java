public class Main {
    public static void main(String[] args) {
        /* Main en que creamos dos empleados y mostramos sus informaciones por la pantalla */
        Empleado empleado1 = new Desarrollador("John", 1200, "Dep1", "Python");
        Empleado empleado2 = new Gerente("Joe", 1400, "Dep2", 500);

        empleado1.mostrarInformacion();
        empleado2.mostrarInformacion();
    }
}
