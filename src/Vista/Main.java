/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Vista;
import java.util.Scanner;
import Modelo.Mascota;
/**
 *
 * @author fox
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

        // Crear la mascota
        Mascota mi = new Mascota();

        // Valores iniciales
        System.out.print("Nombre de tu mascota: ");
        mi.nombre = scanner.nextLine();
        mi.hambre = 50;
        mi.energia = 50;
        mi.feliz = false;

        System.out.println("\n¡Bienvenido! Tu mascota " + mi.nombre + " te espera.");

        int opcion;

        do {
            System.out.println("\n======= MASCOTA VIRTUAL =======");
            System.out.println("1. Alimentar");
            System.out.println("2. Jugar");
            System.out.println("3. Dormir");
            System.out.println("4. Ver estado");
            System.out.println("0. Salir");
            System.out.println("===============================");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    mi.comer();
                    break;
                case 2:
                    mi.jugar();
                    break;
                case 3:
                    mi.dormir();
                    break;
                case 4:
                    String info = mi.verEstado();
                    System.out.println(info);
                    break;
                case 0:
                    System.out.println("\n¡Chao! Cuida a " + mi.nombre);
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
                    break;
            }
        } while (opcion != 0);

        scanner.close();
    }

    }
    

