package diccionario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Diccionario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		var diccionario = new HashMap<String, String>();
		Scanner sc = new Scanner(System.in);
		// 10 palabras
		diccionario.put("hola", "hello");
		diccionario.put("hi", "hola");
		diccionario.put("adios", "bye");
		diccionario.put("can", "puedo, poder");
		diccionario.put("tu", "you");
		diccionario.put("why", "porque");
		diccionario.put("que_tal", "klk");
		diccionario.put("dog", "perro");
		diccionario.put("cat", "gato");

		ArrayList<String> seleccionadas = obtenerPalabras(diccionario, 5);
		int puntos = 0;
		for (String string : seleccionadas) {
			System.out.println("palabra en español: " + string);
			System.out.println("palabra ingles: ");
			String palabraUsuario = sc.nextLine();
			if (diccionario.get(string).equalsIgnoreCase(palabraUsuario)) {
				System.out.println("respuesta correcta");
				puntos++;
			} else {
				System.out.println("respuesta incorrecta");
			}
		}
		System.out.println("puntos totales mi rey!: " + puntos);
	}

	private static ArrayList<String> obtenerPalabras(HashMap<String, String> diccionario, int numPalabras) {
		var listaEspañol = new ArrayList<String>(diccionario.keySet());
		var rd = new Random();
		var listaSeleccionada = new ArrayList<String>();
		for (int i = 1; i <= numPalabras; i++) {
			boolean nueva = false;
			do {
				int posicion = rd.nextInt(listaEspañol.size());
				String palabra = listaEspañol.get(posicion);
				if (!listaSeleccionada.equals(palabra)) {
					listaSeleccionada.add(palabra);
					nueva=true;
				}
			} while (!nueva);
		}
		return listaSeleccionada;
	}
	private static ArrayList<String> obtenerPalabras2(HashMap<String, String> diccionario, int numPalabras) {
		List<String> resu = new ArrayList<String>(diccionario.keySet()).subList(0, numPalabras);
		return new ArrayList<String>(resu);
	}

}
