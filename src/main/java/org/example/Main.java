package org.example;

import java.util.Scanner;


public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            long numero;
            do {
                numero = sc.nextLong();

                if (numero >= 0) {
                    if (esHyperpar(numero)) {
                        System.out.println("SI");
                    } else {
                        System.out.println("NON");
                    }
                }
            } while (numero >= 0);

            sc.close();
        }

        private static boolean esHyperpar(long numero) {
            if (numero == 0) {
                return true;
            }
            while (numero > 0) {
                long digito = numero % 10;
                if (digito % 2 != 0) {
                    return false;
                }
                numero /= 10;
            }
            return true;
        }
    }