import java.io.FileWriter;
import java.io.IOException;
public class Ticket {
    private char rowLetter;
    private int seatNumber;
    private Person passenger;
    private double price;

    public Ticket(char rowLetter, int seatNumber, Person passenger) {
        this.rowLetter = rowLetter;
        this.seatNumber = seatNumber;
        this.passenger = passenger;
    }

    public char getRowLetter() {
        return rowLetter;
    }

    public void setRowLetter(char rowLetter) {
        this.rowLetter = rowLetter;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Person getPassenger() {
        return passenger;
    }

    public void setPassenger(Person passenger) {
        this.passenger = passenger;
    }

    public void save(double seatPrice) {
        String fileName = rowLetter + String.valueOf(seatNumber) + ".txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Ticket Information\n");
            writer.write("Row: " + rowLetter + "\n");
            writer.write("Seat Number: " + seatNumber + "\n");
            writer.write("Seat Price: £" + seatPrice + "\n");
            writer.write("Passenger Information:\n");
            writer.write("Name: " + passenger.getName() + "\n");
            writer.write("Surname: " + passenger.getSurname() + "\n");
            writer.write("Email: " + passenger.getEmail() + "\n");
            System.out.println("Ticket information saved to file: " + fileName);
        } catch (IOException e) {
            System.out.println("An error occurred while saving the ticket information.");
            e.printStackTrace();
        }
    }

    public void printTicketInfo() {
        System.out.println("Row: " + rowLetter);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Price: £" + price);
        System.out.println("Passenger Details:");
        passenger.printPersonInfo();
    }
}
