package entities;

import java.util.Objects;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private final int NB_CAGES =25;
    private int nbrAnimals;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.nbrAnimals = 0;
        this.animals = new Animal[25];
    }

    public Zoo() {
        this.animals = new Animal[25];
        this.nbrAnimals = 0;
    }

    public boolean addAnimal(Animal animalToAdd) {
        if ( isZooFull() ) {
            return false;
        }
        if (isValid(animalToAdd)) {
            animals[nbrAnimals] = animalToAdd;
            nbrAnimals++;
            System.out.println("entities.Animal " + animalToAdd.getName() + " added to the zoo.");
            return true;
        }
        return false;
    }

    public boolean removeAnimal(Animal animalToRemove) {
        int index = searchAnimal(animalToRemove);
        if (index == -1) {
            return false;
        } else {
            int i = index;
            while (i < nbrAnimals - 1) {
                animals[i] = animals[i + 1];
                i++;
            }
            animals[nbrAnimals - 1] = null;
            nbrAnimals--;
            System.out.println("entities.Animal " + animalToRemove.getName() + " removed from the zoo.");
            return true;
        }
    }

    private boolean isValid(Animal animalToAdd) {
        return searchAnimal(animalToAdd) == -1;
    }

    public String GetAnimals() {
        StringBuilder animalsReturned = new StringBuilder(" this is the list of the animals : [ ");
        for (Animal animal : animals) {
            if (animal != null) {
                animalsReturned.append(animal.getName()).append(" , ");
            }
        }
        return animalsReturned + "]";

    }

    public void displayZoo() {
        System.out.println("this is the name of the zoo: " + this.name);
        System.out.println("this is the city of the zoo: " + this.city);
        System.out.println("this is the number of cages in the zoo: " + NB_CAGES);
        for (Animal animal : animals) {
            if (animal != null) {
                System.out.println("this is the family of the animal: " + animal.getFamily());
                System.out.println("this is the name of the animal: " + animal.getName());
                System.out.println("this is the age of the animal: " + animal.getAge());
            }
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (Objects.equals(animals[i].getName(), animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    public boolean isZooFull() {
        return nbrAnimals == NB_CAGES;
    }

    @Override
    public String toString() {
        return "this animal " + name + " is " + city + " does have  " + NB_CAGES + " cages" + GetAnimals();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.isEmpty()){
            System.out.println("name can't be empty");
            return;
        }
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNbrAnimals() {
        return nbrAnimals;
    }

    public void setNbrAnimals(int nbrAnimals) {
        this.nbrAnimals = nbrAnimals;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public void setAnimals(Animal[] animals) {
        this.animals = animals;
    }

    public int getNB_CAGES() {
        return NB_CAGES;
    }
}
