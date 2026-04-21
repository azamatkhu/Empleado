/* Clase Desarrollador que hace una herencia a Empleado */
public class Desarrollador extends Empleado{
    /* Las variables de diferentes tipos  */
    String lenguajeProgramacion;

    /* Un constructor de Gerente */
    public Desarrollador(String nombre, double salario, String departamento, String lenguajeProgramacion) {
        super(nombre, salario, departamento);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    /* El metodo de mostrarInformacion sobreescrito */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Lenguaje programacion: " + lenguajeProgramacion);
    }
}
