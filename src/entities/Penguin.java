package entities;

public class Penguin extends Aquatic{

    private float swimmingDepth;
    public Penguin(){
    }
    public Penguin(String family, String name, int age, boolean isMammal,String habitat ,float swimmingDepth ) {
//        super(family, name, age, isMammal, habitat);
        this.family = family;
        this.name  = name;
        this.age = age;
        this.isMammal = isMammal;
        this.habitat = habitat;
        this.swimmingDepth = swimmingDepth;
    }

    public float swimmingDepth(){
        return swimmingDepth;
    }

    public void setSwimmingDepth(float swimmingDepth) {
        this.swimmingDepth = swimmingDepth;
    }
}
