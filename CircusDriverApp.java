
package BobsCircus;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {

public static void main(String[] args) {

Circus circus = new Circus();
Scanner scanner = new Scanner(System.in);
boolean exit = false;

System.out.println("Welcome to Bob's Circus Management System!");

while (!exit) {
try {
System.out.println("\nMenu:");
System.out.println("1. Add Animal");
System.out.println("2. Add Person");
System.out.println("3. Add Building");
System.out.println("4. Generate Ticket");
System.out.println("5. Display All Animals");
System.out.println("6. Display All Persons");
System.out.println("7. Display All Buildings");
System.out.println("8. Sort Animals by Age");
System.out.println("9. Sort Animals by Name");
System.out.println("10. Search Animal by Name");
System.out.println("11. Exit");

System.out.print("Choose an option: ");
int choice = validateInput(scanner);

switch (choice) {
case 1:
handleAddAnimal(circus, scanner);
break;

case 2:
handleAddPerson(circus, scanner);
break;

case 3:
handleAddBuilding(circus, scanner);
break;

case 4:
handleGenerateTicket(circus, scanner);
break;

case 5:
System.out.println("Displaying all animals:");
circus.displayAllAnimals();
break;

case 6:
System.out.println("Displaying all persons:");
circus.displayAllPersons();
break;

case 7:
System.out.println("Displaying all buildings:");
circus.displayAllBuildings();
break;

case 8:
circus.sortAnimalsByAge();
System.out.println("Animals sorted by age.");
circus.displayAllAnimals();
break;

case 9:
circus.sortAnimalsByName();
System.out.println("Animals sorted by name.");
circus.displayAllAnimals();
break;

case 10:
System.out.print("Enter animal name to search: ");
String searchName = scanner.nextLine();
circus.searchAnimalByName(searchName);
break;

case 11:
exit = true;
System.out.println("Exiting Bob's Circus Management System. Goodbye!");
break;

default:
System.out.println("Invalid option. Please choose again.");
}

} catch (InputMismatchException e) {
System.out.println("Invalid input. Please enter a number.");
scanner.nextLine();
} catch (Exception e) {
System.out.println("An unexpected error occurred: " + e.getMessage());
}
}

scanner.close();
}

private static int validateInput(Scanner scanner) {
int input = scanner.nextInt();
scanner.nextLine();
return input;
}

private static void handleAddAnimal(Circus circus, Scanner scanner) {
System.out.println("\nSelect animal type:");
System.out.println("1. Dog");
System.out.println("2. Horse");
System.out.println("3. Bird");
System.out.println("4. Lion");
System.out.print("Enter choice: ");

int type = validateInput(scanner);

System.out.print("Enter animal name: ");
String name = scanner.nextLine();

System.out.print("Enter animal age: ");
int age = validateInput(scanner);

System.out.print("Enter species: ");
String species = scanner.nextLine();

System.out.print("Enter color: ");
String color = scanner.nextLine();

System.out.print("Enter image path: ");
String imagePath = scanner.nextLine();

switch (type) {
case 1:
circus.addAnimal(new Dog(name, age, species, color, imagePath));
break;

case 2:
circus.addAnimal(new Horse(name, age, species, color, imagePath));
break;

case 3:
circus.addAnimal(new Bird(name, age, species, color, imagePath));
break;

case 4:
circus.addAnimal(new Lion(name, age, species, color, imagePath));
break;

default:
System.out.println("Invalid animal type.");
return;
}

System.out.println("Animal added successfully.");
}

private static void handleAddPerson(Circus circus, Scanner scanner) {
System.out.println("\nSelect person type:");
System.out.println("1. Clerk");
System.out.println("2. Acrobatic");
System.out.print("Enter choice: ");

int type = validateInput(scanner);

System.out.print("Enter name: ");
String name = scanner.nextLine();

System.out.print("Enter age: ");
int age = validateInput(scanner);

System.out.print("Enter years worked: ");
int yearsWorked = validateInput(scanner);

System.out.print("Enter job: ");
String job = scanner.nextLine();

System.out.print("Enter image path: ");
String imagePath = scanner.nextLine();

switch (type) {
case 1:
circus.addPerson(new Clerk(name, age, yearsWorked, job, imagePath));
break;

case 2:
circus.addPerson(new Acrobatic(name, age, yearsWorked, job, imagePath));
break;

default:
System.out.println("Invalid person type.");
return;
}

System.out.println("Person added successfully.");
}

private static void handleAddBuilding(Circus circus, Scanner scanner) {
System.out.println("\nSelect building type:");
System.out.println("1. Arena");
System.out.println("2. Ticketing Office");
System.out.print("Enter choice: ");

int type = validateInput(scanner);

System.out.print("Enter color: ");
String color = scanner.nextLine();

System.out.print("Enter length: ");
double length = scanner.nextDouble();

System.out.print("Enter width: ");
double width = scanner.nextDouble();
scanner.nextLine();

System.out.print("Enter image path: ");
String imagePath = scanner.nextLine();

switch (type) {
case 1:
circus.addBuilding(new Arena(color, length, width, imagePath));
break;

case 2:
circus.addBuilding(new TicketingOffice(color, length, width, imagePath));
break;

default:
System.out.println("Invalid building type.");
return;
}

System.out.println("Building added successfully.");
}

private static void handleGenerateTicket(Circus circus, Scanner scanner) {
boolean addMoreTickets = true;

while (addMoreTickets) {
System.out.print("\nEnter ticket base price: ");
double basePrice = scanner.nextDouble();
scanner.nextLine();

System.out.print("Enter day of week: ");
String dayOfWeek = scanner.nextLine();

System.out.print("Enter customer type (child/student/adult/senior): ");
String customerType = scanner.nextLine();

System.out.print("Enter seat location (lower/t-level/upper): ");
String seatLocation = scanner.nextLine();

System.out.print("Enter number of tickets: ");
int numberOfTickets = scanner.nextInt();
scanner.nextLine();

Ticket ticket = new Ticket(dayOfWeek, basePrice, customerType, seatLocation, numberOfTickets);
circus.addTicket(ticket);

System.out.println("\nTicket created:");
System.out.println(ticket);

System.out.print("\nDo you want to add more tickets? (y/n): ");
String response = scanner.nextLine();

addMoreTickets = response.equalsIgnoreCase("y");
}

System.out.println("\nTicket calculation completed.");
circus.displayAllTickets();
}
}