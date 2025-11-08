package entities;

public  class Terrestrial extends Animal {

    private int nbrLegs;


    public Terrestrial(){

    }
    public Terrestrial(String family, String name, int age, boolean isMammal,int nbrLegs) {
//        super(family, name, age, isMammal);
        this.family = family;
        this.name  = name;
        this.age = age;
        this.isMammal = isMammal;
        this.nbrLegs = nbrLegs;
    }
    public int getNbrLegs(){
        return nbrLegs;
    }
    public void setNbrLegs(int nbrLegs){
        this.nbrLegs = nbrLegs;
    }
}
