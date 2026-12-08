import Model.AdaptRectangle;
import Model.Carre;
import Model.Rectangle;

public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");

        Carre carre = new Carre(10);
            System.out.println(carre.Aire());
            System.out.println(carre.Perimetre());

        AdaptRectangle adaptRectangle = new AdaptRectangle(new Rectangle(12, 2));
            System.out.println("l'aire du rectangle est: " + adaptRectangle.Aire());
            System.out.println("le périmétre du rectangle est: " + adaptRectangle.Perimetre());
    }
}
