package entities;
public class Rettangolo {

    private double height;
            private double width;
                    public Rettangolo(double height, double width){
        this.height= height;
                this.width= width;
                    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public double getPerimeter(){
                        return (height+height+width+width);
                    }
                    public double getArea(){
                        return (width*height);
                    }

    public void stampaRettangolo() {
        System.out.println("Il perimetro è: " + this.getPerimeter());
        System.out.println("L'area è: " + this.getArea());
    }
    public void stampaDueRettangoli(Rettangolo altro) {
        double sommaPerimetri = this.getPerimeter() + altro.getPerimeter();
        double sommaAree = this.getArea() + altro.getArea();

        System.out.println("Somma perimetri: " + sommaPerimetri);
        System.out.println("Somma aree: " + sommaAree);
    }
}
