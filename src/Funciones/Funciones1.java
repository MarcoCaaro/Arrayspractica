package Funciones;

import java.util.Iterator;
import java.util.Scanner;

public class Funciones1 {
	public static void main(String[] args) {
	
		System.out.println("Introduce los numeros: ");
		Scanner sc = new Scanner(System.in);
		
		int[] Tabla = new int[4];
		
		for (int i = 0; i<Tabla.length;i++) {
			Tabla[i] = sc.nextInt();	
		}
			
			System.out.println("El resultado de los numeros es: " + sumaEnteros(Tabla));
		
}
	public static int sumaEnteros (int [] Array) {
		
		int suma = 0;
		for (int i = 0; i<Array.length;i++) {
			
			suma += Array[i];			
			
		}
		return suma;
	}
}
