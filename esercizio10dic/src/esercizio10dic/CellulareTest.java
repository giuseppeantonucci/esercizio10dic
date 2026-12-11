package esercizio10dic;

import java.util.Scanner;

public class CellulareTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Cellulare telefono = new Cellulare();

        int scelta = 0;

        while (scelta != 7) {

            System.out.println();
            System.out.println("===== CELLULARE =====");
            System.out.println("1. Ricarica");
            System.out.println("2. Imposta tariffa");
            System.out.println("3. Effettua chiamata");
            System.out.println("4. Visualizza credito");
            System.out.println("5. Visualizza chiamate");
            System.out.println("6. Azzera chiamate");
            System.out.println("7. Spegni cellulare");
            System.out.println("=====================");
            System.out.println("Seleziona un'opzione:");

            scelta = scanner.nextInt();

            switch (scelta) {

                case 1:

                    System.out.println("Inserisci importo: 5, 10 o 25 euro");

                    int importo = scanner.nextInt();

                    telefono.ricarica(importo);

                    break;

                case 2:

                    System.out.println("Inserisci tariffa in centesimi al minuto:");

                    double tariffa = scanner.nextDouble();

                    telefono.impostaTariffa(tariffa);

                    break;

                case 3:

                    if (telefono.getCredito() <= 0) {

                        System.out.println("Credito insufficiente.");

                    } else if (telefono.getTariffa() <= 0) {

                        System.out.println("Impostare prima una tariffa.");

                    } else if (telefono.getCredito() < telefono.getTariffa() / 100) {

                        System.out.println("Credito insufficiente per chiamare.");

                    } else {

                        System.out.println("Inserisci numero di telefono:");

                        String numero = scanner.next();

                        System.out.println("Inserisci durata in minuti:");

                        int minuti = scanner.nextInt();

                        telefono.chiama(numero, minuti);

                    }

                    break;

                case 4:

                    telefono.mostraCredito();

                    break;

                case 5:

                    telefono.mostraChiamate();

                    break;

                case 6:

                    telefono.azzeraChiamate();

                    break;

                case 7:

                    telefono.spegni();

                    break;

                default:

                    System.out.println("Opzione non valida.");

                    break;

            }

        }

        scanner.close();

        System.exit(0);

    }

}