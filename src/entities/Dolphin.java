package entities;

public class Dolphin extends Aquatic{
    private float swimmingSpeed;
    public Dolphin(){
    }
    public Dolphin(String family, String name, int age, boolean isMammal,String habitat ,float swimmingSpeed ) {
//        super(family, name, age, isMammal, habitat);
        this.family = family;
        this.name  = name;
        this.age = age;
        this.isMammal = isMammal;
        this.habitat = habitat;
        this.swimmingSpeed = swimmingSpeed;
    }

    public float swimmingSpeed(){
        return swimmingSpeed;
    }

    public void setSwimmingSpeed(float swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }
}
