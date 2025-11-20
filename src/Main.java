
public class Main {
    public static void main(String[] args){
        Forme[] f1= new Forme[]{
                new Cercle(6),
                new Cercle(7),
                new Rectangle(5,10),
                new Rectangle(4,6),
                new Rectangle(2,5),
                new Triangle(5,10)
        };
        for (Forme f:f1){
            System.out.println("Aire: "+ f.calculerAire());
        }
        Employe[] E= new Employe[]{
                new EmployeCommission("Amal",5000,34,90),
                new EmployeHoraire("Amal", 5000,41,7),
                new EmployeCommission("Sara",7000,40,90),
                new EmployeHoraire("Sara", 7000,41,8),
        };
        for (Employe E1:E){
            System.out.println("salaire: "+E1.calculerSalaire());
        }






    }
}

