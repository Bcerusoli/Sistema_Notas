import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class main {
	private static final List<Estudiante> estudiantes = new ArrayList<>();
	private static final List<Profesor> profesores = new ArrayList<>();
	private static final List<Clase> clases = new ArrayList<>();

	public static void main(String[] args) {
		cargarDatosEstaticos();

		Scanner scanner = new Scanner(System.in);
		boolean continuar = true;

		while (continuar) {
			System.out.println("//Sistema de Calificacion//");
			System.out.println("1. Crear estudiante");
			System.out.println("2. Crear profesor");
			System.out.println("3. Crear clase");
			System.out.println("4. Asignar estudiante a la clase");
			System.out.println("5. Asignar docente a la clase");
			System.out.println("6. Asignar notas");
			System.out.println("7. Mostrar lista de clases");
			System.out.println("8. Mostrar integrantes de la clase");
			System.out.println("9. Mostrar estudiantes");
			System.out.println("10. Salir");
			System.out.print("Selecciona una opcion: ");

			String opcion = scanner.nextLine();

			switch (opcion) {
				case "1":
					Estudiante estudiante = Estudiante.crearEstudiantePorConsola(scanner);
					estudiantes.add(estudiante);
					System.out.println("Estudiante creado: " + estudiante);
					break;
				case "2":
					Profesor profesor = Profesor.crearProfesorPorConsola(scanner);
					profesores.add(profesor);
					System.out.println("Profesor creado: " + profesor);
					break;
				case "3":
					Clase clase = Clase.crearClase(scanner);
					clases.add(clase);
					System.out.println("Clase creada: " + clase);
					break;
				case "4":
					asignarEstudianteAClase(scanner);
					break;
				case "5":
					asignarDocenteAClase(scanner);
					break;
				case "6":
					asignarNotas(scanner);
					break;
				case "7":
					mostrarListaClases();
					break;
				case "8":
					mostrarIntegrantesDeClase(scanner);
					break;
				case "9":
					mostrarEstudiantes();
					break;
				case "10":
					continuar = false;
					System.out.println("Saliendo del sistema");
					break;
				default:
					System.out.println("Opcion invalida. Intenta de nuevo.");
			}
		}

		scanner.close();
	}

	private static void cargarDatosEstaticos() {
		if (!estudiantes.isEmpty() || !profesores.isEmpty() || !clases.isEmpty()) {
			return;
		}

		estudiantes.add(Estudiante.crearEstatico("Ana", "Lopez", 15));
		estudiantes.add(Estudiante.crearEstatico("Bruno", "Perez", 16));
		estudiantes.add(Estudiante.crearEstatico("Carla", "Ruiz", 15));
		estudiantes.add(Estudiante.crearEstatico("Diego", "Martinez", 17));
		estudiantes.add(Estudiante.crearEstatico("Elena", "Gomez", 16));
		estudiantes.add(Estudiante.crearEstatico("Fabian", "Torres", 15));
		estudiantes.add(Estudiante.crearEstatico("Gabriela", "Diaz", 16));
		estudiantes.add(Estudiante.crearEstatico("Hector", "Vargas", 17));
		estudiantes.add(Estudiante.crearEstatico("Isabel", "Castro", 15));

		profesores.add(new Profesor("Jose Carlos", "Gutierrez"));
		profesores.add(new Profesor("Jose Miguel", "Alvarez"));

		clases.add(new Clase("Algebra I", "MAT-01", "110"));
		clases.add(new Clase("Expresion Oral", "LEN-01", "207"));
		clases.add(new Clase("WEB", "PRO-01", "304"));
	}

	private static void mostrarEstudiantes() {
		if (estudiantes.isEmpty()) {
			System.out.println("No hay estudiantes registrados.");
			return;
		}

		for (int indice = 0; indice < estudiantes.size(); indice++) {
			System.out.println((indice + 1) + ". " + estudiantes.get(indice));
		}
	}

	private static void mostrarProfesores() {
		if (profesores.isEmpty()) {
			System.out.println("No hay profesores registrados.");
			return;
		}

		for (int indice = 0; indice < profesores.size(); indice++) {
			System.out.println((indice + 1) + ". " + profesores.get(indice));
		}
	}

	private static void mostrarListaClases() {
		if (clases.isEmpty()) {
			System.out.println("No hay clases registradas.");
			return;
		}

		for (int indice = 0; indice < clases.size(); indice++) {
			System.out.println((indice + 1) + ". " + clases.get(indice).getResumenCorto());
		}
	}

	private static void asignarEstudianteAClase(Scanner scanner) {
		if (estudiantes.isEmpty() || clases.isEmpty()) {
			System.out.println("Debes tener estudiantes y clases registradas.");
			return;
		}

		System.out.println("Selecciona el estudiante:");
		mostrarEstudiantes();
		int indiceEstudiante = leerIndice(scanner, estudiantes.size());

		System.out.println("Selecciona la clase:");
		mostrarListaClases();
		int indiceClase = leerIndice(scanner, clases.size());

		Clase claseSeleccionada = clases.get(indiceClase);
		Estudiante estudianteSeleccionado = estudiantes.get(indiceEstudiante);
		claseSeleccionada.asignarEstudiante(estudianteSeleccionado);

		System.out.println("Estudiante asignado correctamente.");
	}

	private static void asignarDocenteAClase(Scanner scanner) {
		if (profesores.isEmpty() || clases.isEmpty()) {
			System.out.println("Debes tener profesores y clases registradas.");
			return;
		}

		System.out.println("Selecciona el docente:");
		mostrarProfesores();
		int indiceProfesor = leerIndice(scanner, profesores.size());

		System.out.println("Selecciona la clase:");
		mostrarListaClases();
		int indiceClase = leerIndice(scanner, clases.size());

		clases.get(indiceClase).asignarDocente(profesores.get(indiceProfesor));
		System.out.println("Docente asignado correctamente.");
	}

	private static void asignarNotas(Scanner scanner) {
		if (estudiantes.isEmpty()) {
			System.out.println("No hay estudiantes registrados.");
			return;
		}

		System.out.println("Selecciona el estudiante al que deseas registrar notas:");
		mostrarEstudiantes();
		int indiceEstudiante = leerIndice(scanner, estudiantes.size());

		Estudiante estudiante = estudiantes.get(indiceEstudiante);
		estudiante.registrarNotas(scanner);
		System.out.println("Notas registradas para: " + estudiante.getNombreCompleto());
		System.out.println(estudiante.getResumenNotas());
	}

	private static void mostrarIntegrantesDeClase(Scanner scanner) {
		if (clases.isEmpty()) {
			System.out.println("No hay clases registradas.");
			return;
		}

		System.out.println("Selecciona la clase:");
		mostrarListaClases();
		int indiceClase = leerIndice(scanner, clases.size());

		System.out.println(clases.get(indiceClase).mostrarIntegrantes());
	}

	private static int leerIndice(Scanner scanner, int tamanioLista) {
		while (true) {
			System.out.print("Ingresa una opcion: ");

			try {
				int valor = Integer.parseInt(scanner.nextLine());

				if (valor >= 1 && valor <= tamanioLista) {
					return valor - 1;
				}
			} catch (NumberFormatException excepcion) {
			}

			System.out.println("Opcion invalida. Intenta de nuevo.");
		}
	}
}
