package esercizio10dic;

public class Cellulare {

    private double creditoDisponibile;
    private int chiamateEffettuate;
    private double tariffa;

    public void ricarica(int importo) {

        if (importo == 5 || importo == 10 || importo == 25) {

            creditoDisponibile += importo;

            System.out.println("Ricarica effettuata.");

        } else {

            System.out.println("Importo non valido.");

        }

    }

    public void impostaTariffa(double tariffa) {

        if (tariffa > 0) {

            this.tariffa = tariffa;

            System.out.println("Tariffa impostata.");

        } else {

            System.out.println("Tariffa non valida.");

        }

    }

    public double getCredito() {

        return creditoDisponibile;

    }

    public double getTariffa() {

        return tariffa;

    }

    public void chiama(String numero, int minuti) {

        if (minuti <= 0) {

            System.out.println("Durata non valida.");

        } else if (tariffa <= 0) {

            System.out.println("Tariffa non impostata.");

        } else {

            double costo = tariffa * minuti / 100;

            if (creditoDisponibile >= costo) {

                creditoDisponibile -= costo;

                chiamateEffettuate++;

                System.out.println("Chiamata al numero: " + numero);
                System.out.println("Durata: " + minuti + " minuti");
                System.out.println("Costo: " + costo + " euro");

            } else {

                System.out.println("Credito insufficiente.");

            }

        }

    }

    public void mostraCredito() {

        System.out.println("Credito disponibile: " 
                + creditoDisponibile + " euro");

    }

    public void mostraChiamate() {

        System.out.println("Chiamate effettuate: " 
                + chiamateEffettuate);

    }

    public void azzeraChiamate() {

        chiamateEffettuate = 0;

        System.out.println("Contatore chiamate azzerato.");

    }

    public void spegni() {

        System.out.println("Cellulare spento.");

    }

}
