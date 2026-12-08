package Model.Trapeze;

import Model.Icarre;

public class AdaptTrapeze implements Icarre{
    Trapeze trap;

    public AdaptTrapeze(Trapeze trap){
        super();
        this.trap = trap;
    }

    public float Aire(){
        return trap.Aire();
    }

    public float Perimetre(){
        return trap.Perimetre();
    }

}
