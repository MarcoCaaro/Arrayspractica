package Arrays;

import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class ej5 {
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		Random Aleatorio = new Random();
		
		int Array[] = new int[1000];
		
		int numeroAleatorio;
		
		int recorridoTabla = 0;
		
		int numero;
		
		System.out.println("Estos son los numeros aleatorios:  ");
		for(int i = 0; i < Array.length; i++) {
			
			Array[i] = Aleatorio.nextInt(100);
		}
		
		System.out.println("Introduce un numero y te dire si esta dentro de la tabla o no: ");
		 numero = sc.nextInt();
		
		while(recorridoTabla<Array.length && numero != Array[recorridoTabla]) {
			recorridoTabla++;
		}
		
		if(recorridoTabla < Array.length) {
			System.out.println("El numero " + numero + " esta presente en la posicion " + recorridoTabla);
		} else {
			System.out.println("El numero no esta presente en la tabla");
		}
		
		
		
		sc.close();
		
}
}
