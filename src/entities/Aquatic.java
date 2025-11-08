package entities;

public class Aquatic extends Animal {

    protected String habitat;

    public Aquatic(){

    }

    public Aquatic(String family, String name, int age, boolean isMammal,String habitat) {
//        super(family, name, age, isMammal);
        this.family = family;
        this.name  = name;
        this.age = age;
        this.isMammal = isMammal;
        this.habitat = habitat;
    }
    public String getHabitat(){
        return this.habitat;
    }
    public void setHabitat(String habitat){
        this.habitat = habitat;
    }
}
