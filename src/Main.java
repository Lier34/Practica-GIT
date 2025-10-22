import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {

        System.out.printf("Rama uno");
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println(" MENÚ DE OPCIONES ");
            System.out.println("1. Escribir algo");
            System.out.println("2. Ver el carácter de una posición aleatoria de la cadena");
            System.out.println("3. Convertir la cadena en un número");
            System.out.println("4. Convertir la cadena en una fecha");
            System.out.println("5. Finalizar");
            System.out.print("Selecciona una opción: ");
        }
            while (!sc.hasNextInt()); {
                System.out.println("Numero incorrecto");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();
    }
}

