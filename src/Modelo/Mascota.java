/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author fox
 */
public class Mascota {
    
        // --- ATRIBUTOS ---
   public String nombre;
    public int hambre;  // 0 = sin hambre, 100 = mucha hambre
    public int energia;  // 0 = cansado, 100 = lleno de energía
    public boolean feliz;

    // --- MÉTODOS ---

    public void comer() {
        if (hambre > 0) {
            hambre = hambre - 20;
            if (hambre < 0) {
                hambre = 0;
            }
            System.out.println(nombre + " comió. Hambre: " + hambre);
        } else {
            System.out.println(nombre + " no tiene hambre.");
        }
    }

    public void jugar() {
        if (energia >= 20) {
            energia = energia - 20;
            hambre = hambre + 10;
            feliz = true;
            System.out.println(nombre + " jugó feliz!");
        } else {
            System.out.println(nombre + " está muy cansado/a para jugar.");
        }
    }

    public void dormir() {
        energia = energia + 30;
        if (energia > 100) {
            energia = 100;
        }
        System.out.println(nombre + " durmió. Energía: " + energia);
    }

   public String verEstado() {
        String estado = "--- Estado de " + nombre + " ---\n";
        estado = estado + "Hambre: " + hambre + "/100\n";
        estado = estado + "Energía: " + energia + "/100\n";
        if (feliz) {
            estado = estado + "Humor: Feliz :)";
        } else {
            estado = estado + "Humor: Triste :(";
        }
        return estado;
    }
}

    

