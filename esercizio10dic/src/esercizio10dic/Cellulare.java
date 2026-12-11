package esercizio10dic;

public class Cellulare {

	    private double creditoDisponibile;
	    private int chiamateEffettuate;
	    private double tariffa;

	    public void ricarica(int importo) {

	        if (importo == 5 || importo == 10 || importo == 25) {

	            creditoDisponibile = creditoDisponibile + importo;

	            System.out.println("SMS: Ricarica effettuata!");

	        } else {

	            System.out.println("Importo non valido.");
	        }
	    }

	    public void impostaTariffa(double centesimi) {

	        if (centesimi > 0) {

	            tariffa = centesimi;

	            System.out.println("SMS: Tariffa impostata correttamente.");

	        } else {

	            System.out.println("Tariffa non valida.");
	        }
	    }

	    public void chiama(String numero, int minuti) {

	        if (creditoDisponibile <= 0) {

	            System.out.println("Credito insufficiente.");

	        } else if (tariffa <= 0) {

	            System.out.println("Nessuna tariffa impostata.");

	        } else if (minuti <= 0) {

	            System.out.println("Durata non valida.");

	        } else {

	            double costo = tariffa * minuti / 100;

	            System.out.println("Chiamata verso: " + numero);

	            chiamateEffettuate++;

	            if (costo > creditoDisponibile) {

	                creditoDisponibile = 0;

	                System.out.println("SMS: Chiamata interrotta. Credito esaurito.");

	            } else {

	                creditoDisponibile = creditoDisponibile - costo;

	                System.out.println("Chiamata terminata.");

	                System.out.println("Costo chiamata: " + costo + " euro");
	            }
	        }
	    }

	    public void mostraCredito() {

	        System.out.println("Credito disponibile: " + creditoDisponibile + " euro");
	    }

	    public void mostraChiamate() {

	        System.out.println("Chiamate effettuate: " + chiamateEffettuate);
	    }
	    
	    public void azzeraChiamate() {

	        chiamateEffettuate = 0;

	        System.out.println("SMS: Contatore chiamate azzerato.");
	    }
	    
	    public void spegni() {

	        System.out.println("Cellulare spento.");
	    }
	}
