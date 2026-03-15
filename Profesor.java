import java.util.Scanner;

public class Profesor {
    String nombre;
    String apellido;

    public Profesor(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
      
        
    }

    public static Profesor crearProfesorPorConsola(Scanner scanner) {
        System.out.print("Ingresa el nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingresa el apellido: ");
        String apellido = scanner.nextLine();


        return new Profesor(nombre, apellido);
    }

    @Override
    public String toString() {
        return "Profesor{nombre='" + nombre + "', apellido='" + apellido + "'}";
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}