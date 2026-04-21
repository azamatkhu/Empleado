/* Clase Gerente que hace una herencia a Empleado */
public class Gerente extends Empleado {
    /* Las variables de diferentes tipos  */
    int bono;

    /* Un constructor de Gerente */
    public Gerente(String nombre, double salario, String departamento , int bono) {
        super(nombre, salario, departamento);
        this.bono = bono;
    }

    /* El metodo de mostrarInformacion sobreescrito */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Bono: " + bono);
    }
}
