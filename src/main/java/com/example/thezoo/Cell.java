package com.example.thezoo;

import java.util.ArrayList;
import java.util.List;

class Cell {
    private final List<Animal> animals;
    private final String name;

    public Cell(String name) {
        this.animals = new ArrayList<>();
        this.name = name;
    }

    public int getNumberOfAnimals() {
        return this.animals.size();
    }

    public void addAnimal(Animal animal) throws Exception {
        if (hasPredator(animal)) {
            throw new Exception("Нельзя добавить хищника в клетку с другими животными");
        }

        if (animals.size() < 4) {
            animals.add(animal);
        }
    }

    public void removeAnimal(Animal animal) {
        this.animals.remove(animal);
    }

    public boolean isEmpty() {
        return animals.isEmpty();
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public String getName() {
        return this.name;
    }

    private boolean hasPredator(Animal animal) {
        for (Animal existingAnimal : animals) {
            if (existingAnimal.getType().equals("Хищник") && !existingAnimal.getSpecies().equals(animal.getSpecies())) {
                return true;
            }
        }
        return false;
    }
}
