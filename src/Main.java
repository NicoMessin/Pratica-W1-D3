import entities.Rettangolo;

public class Main {
    public static void main(String[] args) {
        Rettangolo r1 = new Rettangolo(5,3);
        Rettangolo r2 = new Rettangolo(2,6);
                r1.stampaRettangolo();
                r2.stampaRettangolo();
                r1.stampaDueRettangoli(r2);
    }
}
