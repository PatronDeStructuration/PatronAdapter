package Model.Trapeze;

public class Trapeze {

    public float Gbase;
    public float Pbase;
    public float Hauteur;
    public float cote1;
    public float cote2;


    public Trapeze(float Gb, float Pb, float haut, float c1, float c2){
        this.Gbase = Gb;
        this.Pbase = Pb;
        this.Hauteur = haut;
        this.cote1 = c1;
        this.cote2 = c2;
    }

    public float Aire(){
        return ((Gbase+Pbase)*Hauteur)/2;
    }

    public float Perimetre(){
        return Gbase+Pbase+cote1+cote2;
    }
}
