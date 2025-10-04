package com.example.thezoo;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ZooController {
    private final Zoo zoo = new Zoo();
    @FXML
    private TextField cellName, selectedCellName, numberOfAnimals, animalName, animalType;
    @FXML
    private TextArea textArea;

    @FXML
    private void addCell() {
        String cellName = this.cellName.getText();
        if (!cellName.equals("")) {
            this.zoo.addCell(new Cell(cellName));
            System.out.println("Клетка добавлена успешно.");
        } else {
            throw new RuntimeException("Поле названия клетки не должно быть пустым.");
        }
    }

    @FXML
    private void removeCell() {
        String cellName = this.cellName.getText();
        if (!cellName.equals("")) {
            this.zoo.removeCell(cellName);
            System.out.println("Клетка удалена успешно.");
        } else {
            throw new RuntimeException("Поле названия клетки не должно быть пустым.");
        }
    }

    private void setNumberOfAnimals(Cell selectedCell) {
        this.numberOfAnimals.setText(Integer.toString(selectedCell.getNumberOfAnimals()));
    }

    private void displayAnimalsInTheCell(Cell selectedCell) {
        this.textArea.setText("");
        for (int i = 0; i < selectedCell.getNumberOfAnimals(); i++) {
            Animal animal = selectedCell.getAnimals().get(i);
            this.textArea.appendText("Животное " + i + ":\n");
            this.textArea.appendText("Имя животного: " + animal.getName() + ", Тип животного: " + animal.getType() + "\n");
        }
    }

    @FXML
    private void addAnimal() throws Exception {
        String selectedCellName = this.selectedCellName.getText(), animalName = this.animalName.getText(),
                animalType = this.animalType.getText();
        if (!selectedCellName.equals("") && !animalName.equals("") && !animalType.equals("")) {
            Animal animal;
            switch (animalType) {
                case "Gazelle":
                    animal = new Gazelle(animalName);
                    break;
                case "Lion":
                    animal = new Lion(animalName);
                    break;
                case "Tiger":
                    animal = new Tiger(animalName);
                    break;
                case "Zebra":
                    animal = new Zebra(animalName);
                    break;
                default:
                    throw new RuntimeException("Неправильный введённый тип животного.");
            }
            Cell selectedCell = this.zoo.getCellByName(selectedCellName);
            selectedCell.addAnimal(animal);
            System.out.println("Животное добавлено успешно.");
            this.setNumberOfAnimals(selectedCell);
            this.displayAnimalsInTheCell(selectedCell);
        } else {
            throw new RuntimeException("Поле названия и тип животного не должны быть пустыми.");
        }
    }

    @FXML
    private void removeAnimal() {
        String selectedCellName = this.selectedCellName.getText(), animalName = this.animalName.getText();
        if (!selectedCellName.equals("") && !animalName.equals("")) {
            Cell selectedCell = this.zoo.getCellByName(selectedCellName);
            for (Animal animal : selectedCell.getAnimals()) {
                if (animal.getName().equals(animalName)) {
                    selectedCell.removeAnimal(animal);
                    break;
                }
            }
            System.out.println("Животное удалено успешно.");
            this.setNumberOfAnimals(selectedCell);
            this.displayAnimalsInTheCell(selectedCell);
        } else {
            throw new RuntimeException("Поле названия и тип животного не должны быть пустыми.");
        }
    }
}