package BobsCircus;

import java.util.Objects;

public class Bird implements Animal {

// instance variables
private String name;
private int age;
private String species;
private String color;
private String imagePath;

// constructor
public Bird(String name, int age, String species, String color, String imagePath) {
this.name = name;
this.age = age;
this.species = species;
this.color = color;
this.imagePath = imagePath;
}

@Override
public void move() {
System.out.println("Flies.");
}

@Override
public void makeSound() {
System.out.println("Chirp!");
}

@Override
public String getName() {
return name;
}

@Override
public int getAge() {
return age;
}

@Override
public String getSpecies() {
return species;
}

@Override
public String getColor() {
return color;
}

@Override
public String getImagePath() {
return imagePath;
}

@Override
public boolean equals(Object obj) {

// Check for reference equality
if (this == obj) {
return true;
}

// Check for null or different class
if (obj == null || getClass() != obj.getClass()) {
return false;
}

// Compare fields for logical equality
Bird bird = (Bird) obj;

return age == bird.age &&
Objects.equals(name, bird.name) &&
Objects.equals(species, bird.species) &&
Objects.equals(color, bird.color);
}

@Override
public String toString() {
return String.format(
"Bird [Name: %s, Age: %d, Species: %s, Color: %s]",
name, age, species, color);
}
}