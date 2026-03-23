package ejeHashMap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

public class ejeHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		var datuser = new HashMap<String, String>();
		//clave seria login y valor password
		datuser.put("root", "root");
		datuser.put("Alumno1", "alumno1");
		datuser.put("Alumno2", "alumno2");
		datuser.put("Alumno3", "alumno3");
		String login;
		String Contraseña;
		String pass_store;
		int intentos=3;
		boolean salida=false;
		do {
			System.out.println("dime el nombre de usuario: ");
			login = sc.nextLine();	
			System.out.println("dime la contraseña: ");
			Contraseña = sc.nextLine();	
			pass_store = datuser.get(login);
			if (pass_store !=null && pass_store.equals(login)) {
				salida = true;
				break;
			} else {
				intentos--;
				System.out.println("contraseña o usuario incorrectos"
						+ " te quedan estos intentos mi rey!!"+intentos);
			}
		}while(intentos>0);
		
		if (salida) {
			System.out.println("bienvenido mi reyy!!!");
		} else {
			System.out.println("no se encontro el usuario ni la contraseña");
		}
		
	}

}
