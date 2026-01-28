package Arrays;

import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Arraysclases {
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		Random Aleatorio = new Random();
		
		int Array[] = new int[30];
		
		System.out.println("Estos son los numeros aleatorios ordenados: ");
		for(int i = 0; i < Array.length; i++) {
			
			Array[i] = Aleatorio.nextInt(10);
		}
		System.out.println("Estos son los numero sin ordenar: ");
		System.out.println(Arrays.toString(Array));
		
		System.out.println("Ahora los ordenaremos de menor a mayor: ");
		
		Arrays.sort(Array);
		System.out.println(Arrays.toString(Array));
		
		sc.close();
		
}
}
