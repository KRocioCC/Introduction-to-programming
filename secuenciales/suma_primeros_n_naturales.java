// DADO UN NUMERO N DESDE TECLADO
//MOSTRAR LA SUMA DE LOS N PRIMEROS NATURALES
package secuenciales;

import java.util.Scanner;

public class suma_primeros_n_naturales {

	public static void main(String[] args) {
		Scanner sr = new Scanner(System.in);
		
		int N = sr.nextInt();
		if (N > 0) {
			
			int suma = (N * (N +1))/2;
			System.out.println("la suma de los primeros N primeros naturales es:" + suma);
			
		} else {
			System.out.println("N NEGATIVO! NO SE PUEDE EJECUTAR");
		}
		

	}

}
