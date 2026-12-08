import Model.Carre.Carre;
import Model.Rectangle.AdaptRectangle;
import Model.Rectangle.Rectangle;
import Model.Trapeze.AdaptTrapeze;
import Model.Trapeze.Trapeze;

public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");
        Carre carre = new Carre(12);
            System.out.println(carre.Aire());
            System.out.println(carre.Perimetre());

        AdaptRectangle adaptRectangle = new AdaptRectangle(new Rectangle(12,2));
            System.out.println("l'aire du rectangle est de: " + adaptRectangle.Aire());
            System.out.println("le perimetre du rectangle est de: " + adaptRectangle.Perimetre());

        AdaptTrapeze adaptTrapeze = new AdaptTrapeze(new Trapeze(12, 6, 07, 5, 4));
            System.out.println("l'aire du trapeze est de: " + adaptTrapeze.Aire());
            System.out.println("le perimetre du trapeze est de: " + adaptTrapeze.Perimetre());
    }
}
