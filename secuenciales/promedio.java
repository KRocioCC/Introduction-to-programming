// DADAS 3 NOTAS INGRESADAS DESDE TECLADO
//MOSTRAR EL PROMEDIO
package secuenciales;

import java.util.Scanner;

public class promedio {

	public static void main(String[] args) {
		Scanner sr = new Scanner(System.in);
		int notaa = sr.nextInt();
		int notab = sr.nextInt();
		int notac = sr.nextInt();
		
		int suma = (notaa + notab + notac);
		
		int promedio = (suma /3);
		System.out.println("el promedio es:" + promedio);
		
	}

}
