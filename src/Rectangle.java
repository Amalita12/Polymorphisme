public class Rectangle extends Forme{
    private double largeur;
    private double hauteur;

    public Rectangle(double largeur,double hauteur){
        this.hauteur=hauteur;
        this.largeur=largeur;
    }
    @Override
    public double calculerAire(){
        return hauteur*largeur;
    }

}
