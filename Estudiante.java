import java.util.Scanner;

public class Estudiante {
    String nombre;
    String apellido;
    int edad;
    Notas notas;

    public Estudiante(String nombre, String apellido, int edad, Notas notas) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.notas = notas;
    }

    public static Estudiante crearEstudiantePorConsola(Scanner scanner) {
        System.out.print("Ingresa el nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingresa el apellido: ");
        String apellido = scanner.nextLine();

        System.out.print("Ingresa la edad: ");
        int edad = Integer.parseInt(scanner.nextLine());

        Notas notas = new NotasPonderadas();

        return new Estudiante(nombre, apellido, edad, notas);
    }

    public static Estudiante crearEstatico(String nombre, String apellido, int edad) {
        return new Estudiante(nombre, apellido, edad, new NotasPonderadas());
    }

    public void registrarNotas(Scanner scanner) {
        notas.capturarNotas(scanner);
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public String getTipoCalificacion() {
        return notas.getTipo();
    }

    public double getNotaFinal() {
        return notas.calcularNotaFinal();
    }

    public String getResumenNotas() {
        return notas.getResumenCalculo();
    }

    @Override
    public String toString() {
        return "Estudiante{nombre='" + nombre + "', apellido='" + apellido + "', edad=" + edad
                + ", tipoCalificacion='" + notas.getTipo() + "', notaFinal="
                + String.format("%.2f", notas.calcularNotaFinal()) + "}";
    }
}