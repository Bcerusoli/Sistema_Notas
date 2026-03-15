import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public abstract class Notas {
	public abstract void capturarNotas(Scanner scanner);

	public abstract double calcularNotaFinal();

	public abstract String getTipo();

	public abstract String getResumenCalculo();

	protected double leerNotaValida(Scanner scanner, String mensaje) {
		while (true) {
			System.out.print(mensaje);

			try {
				double nota = Double.parseDouble(scanner.nextLine());

				if (nota >= 0 && nota <= 100) {
					return nota;
				}
			} catch (NumberFormatException excepcion) {
			}

			System.out.println("La nota debe estar entre 0 y 100.");
		}
	}

	protected double promedio(double[] valores) {
		if (valores.length == 0) {
			return 0;
		}

		double suma = 0;

		for (double valor : valores) {
			suma += valor;
		}

		return suma / valores.length;
	}

	protected double[] leerNotasConSalida(Scanner scanner, String nombreBloque) {
		List<Double> notas = new ArrayList<>();

		System.out.println("Registro de notas para: " + nombreBloque);

		while (true) {
			double nota = leerNotaValida(scanner, "Ingresa una nota (0-100): ");
			notas.add(nota);

			System.out.print("Deseas agregar otra nota en " + nombreBloque + "? (S/N): ");
			String respuesta = scanner.nextLine().trim();

			if ("N".equalsIgnoreCase(respuesta)) {
				break;
			}
		}

		double[] resultado = new double[notas.size()];

		for (int i = 0; i < notas.size(); i++) {
			resultado[i] = notas.get(i);
		}

		return resultado;
	}
}

class NotasPonderadas extends Notas {
	private double[] parciales = new double[0];
	private double[] examenFinal = new double[0];
	private double[] participacion = new double[0];

	@Override
	public void capturarNotas(Scanner scanner) {
		parciales = leerNotasConSalida(scanner, "Parciales (40%)");
		examenFinal = leerNotasConSalida(scanner, "Examen final (40%)");
		participacion = leerNotasConSalida(scanner, "Participacion (20%)");

		System.out.println(getResumenCalculo());
	}

	@Override
	public double calcularNotaFinal() {
		double promedioParciales = promedio(parciales);
		double promedioExamenFinal = promedio(examenFinal);
		double promedioParticipacion = promedio(participacion);

		return (promedioParciales * 0.40) + (promedioExamenFinal * 0.40) + (promedioParticipacion * 0.20);
	}

	@Override
	public String getTipo() {
		return "Calificacion";
	}

	@Override
	public String getResumenCalculo() {
		double promedioParciales = promedio(parciales);
		double promedioExamenFinal = promedio(examenFinal);
		double promedioParticipacion = promedio(participacion);
		double notaFinal = calcularNotaFinal();

		return "Promedio parciales (40%): " + String.format("%.2f", promedioParciales) + "\n"
				+ "Promedio examen final (40%): " + String.format("%.2f", promedioExamenFinal) + "\n"
				+ "Promedio participacion (20%): " + String.format("%.2f", promedioParticipacion) + "\n"
				+ "Nota final: " + String.format("%.2f", notaFinal);
	}
}
