package matrices;

import java.util.Scanner;

public class matricesUsuario {
	 public static void main(String[] args) {
	        
	        // Matriz de Strings: Fila 0 (Bloques), Fila 1 (Herramientas)
	        String[][] items = {
	            {"Tierra", "Piedra", "Diamante", "Obsidiana"}, // Fila 0
	            {"Pico", "Hacha", "Espada", "Pala"}            // Fila 1
	        };

	        // Accediendo a datos específicos:
	        System.out.println("Material valioso: " + items[0][2]); // Diamante
	        System.out.println("Herramienta principal: " + items[1][0]); // Pico

	        System.out.println("\n--- Tu Inventario ---");

	        // Recorrido con bucles para mostrar todo
	        for (int i = 0; i < items.length; i++) {
	            String categoria = (i == 0) ? "Bloques: " : "Herramientas: ";
	            System.out.print(categoria);
	            
	            for (int j = 0; j < items[i].length; j++) {
	                System.out.print("| " + items[i][j] + " ");
	            }
	            System.out.println("|");
	        }
	    }
}
