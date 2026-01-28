package Arrays;

import java.util.Scanner;
import java.util.Arrays;

public class Act2Bidimensionales {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int [][] Array = new int [4][5];
		
		
		
		System.out.println("Esta es una matriz con numero de dos en dos, pero dejando 0 en las columnas");
		
		for(int i = 0; i<4; i++) {
			System.out.println("Introduce las notas del alumno " + (i + 1));
			for(int j = 0; j<5; j++) {
				System.out.print("Asignatura " + (j + 1) + ": ");
				Array[i][j] = sc.nextInt();			
		}
				
		
			
			}
		System.out.println("Tabla de notas: ");
		
		System.out.println("\t");
		
		for(int j = 0; j<5; j++) {
			 System.out.print( "\t" + "Asig" + (j + 1) );
		}
		
		System.out.println();
		
		for(int i = 0; i<4; i++) {
			System.out.print("Alumno " + (i + 1) + ": ");
			for(int j = 0; j<5; j++) {
				 System.out.print(Array [i][j] + "\t");		
		}
				
		System.out.println();
			
			}
		
		
		
		System.out.println();
		
		for(int i = 0; i<4; i++) {
			System.out.println("Alumno " + (i + 1) + ": ");
			int maxima = 0;
			int minima = 10;
			double media;
			double suma = 0;
			
			for(int j = 0; j<5; j++) {
				
				suma = suma + Array[i][j];
				
				if (maxima < Array[i][j]) {
					maxima = Array[i][j]; 
				}
				
				if (minima > Array[i][j]) {
					minima = Array[i][j]; 
				}
		}
			media = suma / 5;
			System.out.println("Nota maxima: " + maxima);
			System.out.println("Nota minima: " + minima);
			System.out.println("Media: " + media);
		
			
			}
		
		
}
	}