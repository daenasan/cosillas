package Elecciones;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Selector {
	public static void main(String[] args) {
			ArrayList<String> nombres = new ArrayList();
			Scanner sc = new Scanner(System.in);
			System.out.println("Pon un primer nombre: ");
			String nombre = sc.nextLine().trim();
			
			while (nombre.equals("fin") || nombre.isEmpty()) {
				System.out.println("Introduce otra cosa: ");
				nombre = sc.nextLine().trim();
				
			}
			nombres.add(nombre);
			System.out.println("Introduce fin para parar la petición de nombres");
			while (!nombre.equals("fin")) {
				System.out.println("Dame nuevos nombres:");
				 nombre = sc.nextLine().trim();
				
				if (!nombre.equals("fin") || nombre.isEmpty()) {
					nombres.add(nombre);
				}
			}
			Random aleatorio = new Random ();
			int indice = aleatorio.nextInt(nombres.size());
			System.out.println("El ganador es: " + nombres.get(indice));
			sc.close();
	}
}
