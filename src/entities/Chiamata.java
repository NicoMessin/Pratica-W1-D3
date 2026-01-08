package entities;

public class Chiamata {
    String numeroChiamato;
    int durata;

    public Chiamata(String numeroChiamato, int durata) {
        this.numeroChiamato = numeroChiamato;
        this.durata = durata;
    }

    public void stampaChiamata() {
        System.out.println("Chiamata a " + numeroChiamato + " per " + durata + " minuti");
    }
}