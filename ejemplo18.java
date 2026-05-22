import java.util.Scanner;

public class ejemplo18 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        String contraseña;

	        System.out.println("Ingrese contraseña: ");
	        contraseña = sc.nextLine();

	        int longitud = contraseña.length();

	        if (longitud < 8) {
	            System.out.println("Débil");
	        } else if (longitud >= 8 && longitud <= 12) {
	            System.out.println("Aceptable");
	        } else {
	            System.out.println("Fuerte");
	        }
	}

}
