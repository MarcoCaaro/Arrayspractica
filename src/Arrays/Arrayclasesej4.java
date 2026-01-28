package Arrays;

import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Arrayclasesej4 {
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
	
		int Array[] = new int[8];
		
		System.out.println("Esta es la puntuacion de los jugadores ");
		for(int i = 0; i < Array.length; i++) {
			
			Array[i] = sc.nextInt();
		}
		System.out.println("Estas son las puntuaciones sin ordenar: ");
		System.out.println(Arrays.toString(Array));
		
		System.out.println("Ahora los ordenaremos de menor a mayor: ");
		
		Arrays.sort(Array);
		System.out.println(Arrays.toString(Array));
		
		System.out.println("Y ahora de mayor a menor: ");
		
		for(int i = Array.length - 1; i >=0; i--) {
			System.out.print(Array[i] + " ");
		}
		sc.close();
		
}
}
