/* Clase empleado  */
public class Empleado {
    /* Las variables de diferentes tipos  */
    String nombre;
    double salario;
    String departamento;

    /* Un constructor */
    public Empleado(String nombre, double salario, String departamento) {
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = departamento;
    }

    /* Un metodo de mostrar informacion sobre empleado */
    public void mostrarInformacion(){
        System.out.println("Nombre: "+nombre);
        System.out.println("Salario: "+salario);
        System.out.println("Departamento: "+departamento);
    }
}