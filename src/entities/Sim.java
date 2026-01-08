package entities;

public class Sim {
   private String telNumber;
   private double credit;
   private Chiamata[] lastFiveCalls;
   int callIndex;
   public Sim( String telNumber){
this.telNumber = telNumber;
this.lastFiveCalls = new Chiamata[5];
this.callIndex= 0;
   }
   public String getNumberSim (){
return (telNumber);};
   public double credit(){
       return 0;
   }
    public void stampaSim() {
        System.out.println("Numero SIM: " + telNumber);
        System.out.println("Credito: " + credit + " €");
        System.out.println("Ultime chiamate:" );

            }
}
