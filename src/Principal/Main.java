package Principal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.AudioSystem;
import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

public class Main {

	// Colores:
	static final String RESET  = "\u001B[0m";
	static final String ROJO   = "\u001B[31m";
	static final String VERDE  = "\u001B[32m";
	static final String AMARILLO = "\u001B[93m";
	static final String AZUL   = "\u001B[34m";
	static final String MORADO = "\u001B[35m";
	static final String CYAN   = "\u001B[36m";

	public static void main(String[] args)
	{
		// Variables:
		Scanner sc = new Scanner(System.in);
		String filePath = "C:\\Users\\PakoTron24\\Music\\MyMusic\\Rav - YOU FUCKERS WERE ASKING FOR THIS ONE (prod. Ljones).mp3";
		String response; //Desea cambiar la ruta
		File file =new File(filePath);
		
		// Código principal:
		System.out.println(CYAN+"Bienvenido a CoffeeCupMusicPlayer"+RESET);
		System.out.println("Actualmente esta úbicado en "+AMARILLO+filePath+RESET);
		do {
		    System.out.println("¿Desea cambiar de ruta? "+AMARILLO+"(Y/N)"+RESET);
		    response = sc.nextLine().trim().toUpperCase();
		    if (!response.equals("Y") && !response.equals("N")) {
		        System.err.println("ERR0R! Entrada no válida. Por favor ingrese Y o N.");
		    }
		} while (!response.equals("Y") && !response.equals("N"));
		
		if (response.equals("Y")) {
		    System.out.println("Ingrese la nueva ruta:");
		    filePath = sc.nextLine();
		    file = new File(filePath); // ✅ Actualizar el objeto file
		}
		if(!file.exists())
			System.err.println("ERR0R! El archivo no existe");
		if(!file.canRead())
			System.err.println("ERR0R! El archivo no es legible");
		try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){
		    try{
			    FileInputStream fis = new FileInputStream(file);
			    Player player = new Player(fis);
			    System.out.println(VERDE+"▶ Reproduciendo: " + file.getName());
			    player.play();
		    }catch(JavaLayerException e) {
		    	System.err.println("ERR0R! System.err.println(\"ERR0R! Entrada no válida. Por favor ingrese Y o N.\");");
		    }
			    
		    // USAR ARRAYLISTS O HASHMAPS PARA GUARDAR LOS .MP3
		}
		catch(FileNotFoundException e) {
			System.err.println("ERR0R! FileNotFoundException");
		}
		catch(UnsupportedAudioFileException e){
		    System.err.println("ERR0R! No se soporta el siguiente tipo de archivo de audio");
		}
		catch(IOException e){
			System.err.println("ERR0R! IOException");
		}
		finally {
			System.out.println("Adios");
			sc.close();
		}
	}
	
	public static int menu(Scanner sc)
	{
		int opcion;
		
		do {
			System.out.println("");
			System.out.println(" Eliga la opción que desée hacer: ");
			System.out.println(" ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ඞ ");
			System.out.println(" 1 - Create - Dar de alta un libro");
			System.out.println(" 2 - Read - Consultar un libro por su ISBN");
			System.out.println(" 3 - Update - Modificar el título de un libro por su ISBN");
			System.out.println(" 4 - Delete - Eliminar un libro por su ISBN");
			System.out.println(" 5 - Listar los libros");
			System.out.println(" 6 - Salir del programa");
		
			opcion = sc.nextInt();
			sc.nextLine(); //Limpiar buffer
			
			if(opcion < 1 || opcion > 6)
				System.err.println("ERR0R! Introduzca un número del 1 al 6");
			
		}while(opcion < 1 || opcion > 6);

		return opcion;
	}
}