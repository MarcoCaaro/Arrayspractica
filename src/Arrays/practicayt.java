package Arrays;

import java.util.Scanner;
import java.util.Arrays;

public class practicayt {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int [][] Array = new int [5][5];
		
		int numeros = 2;
		
		System.out.println("Esta es una matriz con numero de dos en dos, pero dejando 0 en las columnas");
		
		for(int i = 0; i<5; i++) {
			for(int j = 0; j<5; j++) {
				if(j % 2 == 0) {
					Array[i][j] = 0;
				}
				else {
					Array[i][j] = numeros;
					numeros += 2;
				}
					
		}
				
		
			
			}
		System.out.print(Arrays.deepToString(Array));	
}
}