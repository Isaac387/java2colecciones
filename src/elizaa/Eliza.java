package elizaa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Eliza {
// hacerlo con funciones y tambien añadirle una restriccion de palabras donde si el usuario pone un mala palabra 
// le decimos que esa palabra no la puede meter y si idece tres palabras malas seguidas lo expulso del sistema
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		var palabrasMalas = new ArrayList<>();
		palabrasMalas.add("IDIOTA");
		palabrasMalas.add("ESTÚPIDO");
		palabrasMalas.add("IMBÉCIL");
		palabrasMalas.add("BOBO");
		palabrasMalas.add("TONTO");
		palabrasMalas.add("BASURA");
		palabrasMalas.add("MALDITO");
		palabrasMalas.add("INÚTIL");
		palabrasMalas.add("GROSERO");
		palabrasMalas.add("PAMPLINAS");
		
		var eliza = new HashMap<String, String>();
		
		eliza.put("HOLA", "Hola, ¿que tal?");
		eliza.put("ENCANTADO", "Encantado de conocerte.");
		eliza.put("ADIOS", "Adios, espero volver a verte");
		eliza.put("HORA", "Lo siento, no llevo reloj");
		eliza.put("NOMBRE", "Mi nombre es Eliza");
		
		String mensaje ="Lo siento, no te comprendo";
		String usuario;
			System.out.println("hola dime algo mi rey :");
			
			boolean fin=false;
			do {
				boolean encontrado=false;
				usuario = sc.nextLine().toUpperCase();
				for (String clave : eliza.keySet()) {
					if(usuario.contains(clave)) {
						System.out.println(">"+eliza.get(clave));
						encontrado= true;
					}
					if (usuario.contains("ADIOS")) {
						fin=true;
					}
				}
				if (!encontrado) {
					System.out.println(mensaje);
				}
			}while(!fin );
			
			System.out.println("Muchas gracias por conectarse.");
	}
	public static boolean malapalabra(ArrayList<String> palabras, String frase) {
	    for (String palabra : palabras) {
	        if (frase.contains(palabra.toUpperCase())) {
	            return true;
	        }
	    }
	    return false;
	}
	
}
