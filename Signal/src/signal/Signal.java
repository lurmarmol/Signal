/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package signal;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Signal {

    static Map<String, String> map = new HashMap();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        descifrar();
        System.out.println();
        System.out.print("cuantos mensajes quieres introducir: ");
        int veces = sc.nextInt();
        int cont = 0;
        System.out.print("Clave de cifrado: ");
        int n = sc.nextInt();
        sc.nextLine();
        while (cont < veces) {
            System.out.print("Mensaje: ");
            String s = sc.nextLine();
            encriptar(s, n);
            System.out.println();

            cont++;
        }
    }

    public static void descifrar() {
        Map<String, Integer> mapa = new HashMap();
        String cifrado = "Hqfxhqwur surjudpdgruhv Pdfld-Vhyhur 2026".toLowerCase();
        String cadena[] = cifrado.split("");
        for (int i = 0; i < cadena.length; i++) {
            if (!mapa.containsKey(cadena[i])) {
                mapa.put(cadena[i], 1);
            } else {
                mapa.replace(cadena[i], mapa.get(cadena[i]) + 1);
            }
        }
        for (int i = 0; i < cadena.length; i++) {
            System.out.println(cadena[i]+": "+mapa.get(cadena[i]));
        }

    }

    public static void encriptar(String s, int n) {
        String letras = "abcdefghijklmnopqrstuvwxyz";
        String cadena[] = s.split("");
        String arr[] = letras.split("");
        map.put(" ", " ");
        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length - n - 1) {
                map.put(arr[i], arr[i + n]);
                map.put(arr[i].toUpperCase(), arr[i + n].toUpperCase());

            } else {
                map.put(arr[i], arr[n + arr.length - i + 1]);
                map.put(arr[i].toUpperCase(), arr[n + arr.length - i + 1].toUpperCase());

            }
        }
        for (int i = 0; i < cadena.length; i++) {
            System.out.print(map.get(cadena[i]));
        }
    }

}
