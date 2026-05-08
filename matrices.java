package matrices;

import java.util.Scanner;

public class matrices {
	public static void main(String[] args) throws InterruptedException {
		Scanner entrada = new Scanner(System.in);

		// Matriz ENTERA de 2 filas x 3 columnas
		int[][] bingo = new int[2][3];

		boolean haGanado = false;

		// A MODO DE EJEMPLO: le asigno a la posición [0][0] el valor 8
		bingo[0][0] = 8;

		int numeroGanador = (int) (Math.random() * 99);
		
		System.err.println(numeroGanador);

		// RECORRER PARA CARGAR DATOS
		for (int i = 0; i < bingo.length; i++) { // i recorre filas

			for (int j = 0; j < bingo[i].length; j++) { // j recorre columnas de la fila i

				System.out.print("Ingrese número para posición [" + i + "][" + j + "]: ");
				bingo[i][j] = entrada.nextInt();
			}
		}

		// RECORRER PARA MOSTRAR
		for (int i = 0; i < bingo.length; i++) {
			for (int j = 0; j < bingo[i].length; j++) {
				System.out.print(bingo[i][j] + " | ");
				Thread.sleep(1000); // Espera de 1000 mili segundos (1 segundo)

				if (numeroGanador == bingo[i][j]) {
					haGanado = true;
				//	break;
				}
			}
			 System.out.println(); // Salto de línea al terminar cada fila
		}

		if (haGanado == true) {
			System.out.println("Felicidades!!! Sos el ganador del bingo");
		} else {
			System.out.println("Perdiste :(");
		}

	}
}
