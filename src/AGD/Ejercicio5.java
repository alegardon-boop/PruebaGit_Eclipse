package AGD;

import java.util.Scanner;
// tabla de multiplicar alineada
public class Ejercicio5 {
	
	public static void main(String[] args) {
		int n1;//n1 es el numero que introduce el usuario
		Scanner in = new Scanner (System.in);
		System.out.println("¿Qué tabla de multiplicar quieres?");
		n1=in.nextInt();
		
		System.out.print("tabla del ");
		System.out.println(n1);
		
		System.out.printf("%d * %2d = %3d\n",n1,1,(n1*1));
		System.out.printf("%d * %2d = %3d\n",n1,2,(n1*2));
		System.out.printf("%d * %2d = %3d\n",n1,3,(n1*3));
		System.out.printf("%d * %2d = %3d\n",n1,4,(n1*4));
		System.out.printf("%d * %2d = %3d\n",n1,5,(n1*5));
		System.out.printf("%d * %2d = %3d\n",n1,6,(n1*6));
		System.out.printf("%d * %2d = %3d\n",n1,7,(n1*7));
		System.out.printf("%d * %2d = %3d\n",n1,8,(n1*8));
		System.out.printf("%d * %2d = %3d\n",n1,9,(n1*9));
		System.out.printf("%d * %2d = %3d\n",n1,10,(n1*10));
}}
