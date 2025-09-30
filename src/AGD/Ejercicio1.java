package AGD;
import java.util.Scanner;

public class Ejercicio1 {
//saludar a la persona que escriba su nombre
	public static void main(String[] args) {
		
		String nombre;
		Scanner in = new Scanner (System.in);
			System.out.println("Como te llamas?");
			nombre=in.nextLine();
		
		
		System.out.print("Hola ");
		System.out.print(nombre);
		System.out.println(".");
		// TODO Auto-generated method stub

	}

}