import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Clase {
    String nombre;
    String codigo;
    String aula;
    Profesor docente;
    List<Estudiante> estudiantes;

    public Clase(String nombre, String codigo, String aula) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.aula = aula;
        this.estudiantes = new ArrayList<>();
    }

    public static Clase crearClase(Scanner scanner) {
        System.out.print("Ingresa el nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingresa el código: ");
        String codigo = scanner.nextLine();

        System.out.print("Ingresa el aula: ");
        String aula = scanner.nextLine();

        return new Clase(nombre, codigo, aula);
    }

    public void asignarEstudiante(Estudiante estudiante) {
        if (!estudiantes.contains(estudiante)) {
            estudiantes.add(estudiante);
        }
    }

    public void asignarDocente(Profesor profesor) {
        this.docente = profesor;
    }

    public String getResumenCorto() {
        String nombreDocente = docente == null ? "Sin docente" : docente.getNombreCompleto();
        return codigo + " - " + nombre + " - " + aula + " - Docente: " + nombreDocente
                + " - Estudiantes: " + estudiantes.size();
    }

    public String mostrarIntegrantes() {
        StringBuilder builder = new StringBuilder();
        builder.append("Clase: ").append(nombre)
                .append(" (codigo: ").append(codigo)
                .append(", aula: ").append(aula).append(")\n");
        builder.append("Docente: ")
                .append(docente == null ? "Sin asignar" : docente.getNombreCompleto())
                .append("\n");

        if (estudiantes.isEmpty()) {
            builder.append("No hay estudiantes asignados.");
            return builder.toString();
        }

        for (int indice = 0; indice < estudiantes.size(); indice++) {
            Estudiante estudiante = estudiantes.get(indice);
            builder.append(indice + 1)
                    .append(". ")
                    .append(estudiante.getNombreCompleto())
                    .append(" - Tipo: ")
                    .append(estudiante.getTipoCalificacion())
                    .append(" - Nota final: ")
                    .append(String.format("%.2f", estudiante.getNotaFinal()))
                    .append("\n");
        }

        return builder.toString().trim();
    }

    @Override
    public String toString() {
        return "Clase{nombre='" + nombre + "', codigo='" + codigo + "', aula='" + aula + "', docente='"
                + (docente == null ? "Sin asignar" : docente.getNombreCompleto()) + "', estudiantes="
                + estudiantes.size() + "}";
    }
}