package Model.Rectangle;

public class Rectangle {

    public float longr;
    public float largr;

    public Rectangle(float longr, float largr){
        this.longr = longr;
        this.largr = largr;
    }

    public float Aire(){
        return longr*largr;
    }

    public float Perimetre(){
        return (longr+largr)*2;
    }
}
