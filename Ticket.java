package BobsCircus;

public class Ticket {

private String dayOfWeek;
private double basePrice;
private String customerType;
private String seatLocation;
private int numberOfTickets;

public Ticket(String dayOfWeek, double basePrice, String customerType, String seatLocation, int numberOfTickets) {
this.dayOfWeek = dayOfWeek.toLowerCase();
this.basePrice = basePrice;
this.customerType = customerType.toLowerCase();
this.seatLocation = seatLocation.toLowerCase();
this.numberOfTickets = numberOfTickets;
}

public double calculatePrice() {
double price = basePrice;

if (dayOfWeek.equals("monday") || dayOfWeek.equals("tuesday") ||
dayOfWeek.equals("wednesday") || dayOfWeek.equals("thursday") ||
dayOfWeek.equals("friday")) {
price = price * 0.90;
}

if (customerType.equals("child") || customerType.equals("student")) {
price = price * 0.90;
} else if (customerType.equals("senior")) {
price = price * 0.95;
}

if (seatLocation.equals("t-level")) {
price = price * 2.0;
} else if (seatLocation.equals("upper")) {
price = price * 0.95;
}

return price * numberOfTickets;
}

@Override
public String toString() {
return String.format(
"Ticket [Day: %s, Customer: %s, Seat: %s, Number: %d, Total Price: $%.2f]",
dayOfWeek, customerType, seatLocation, numberOfTickets, calculatePrice()
);
}
}