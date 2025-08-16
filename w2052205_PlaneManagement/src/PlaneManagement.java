import java.util.InputMismatchException;
import java.util.Scanner;


public class PlaneManagement {
    private static Ticket[] soldTickets = new Ticket[52];
    private static int ticketCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int ROWS = 4;
        final int[] SEATS_PER_ROW = {14, 12, 12, 14};
        char[][] seats = new char[ROWS][];

        System.out.println("Welcome to the Plane Management application");//welcome message

        for (int i = 0; i < ROWS; i++) {
            seats[i] = new char[SEATS_PER_ROW[i]];
            for (int j = 0; j < SEATS_PER_ROW[i]; j++) {
                seats[i][j] = 'O';
            }
        }

        while (true) {
            System.out.println("************************************************");
            System.out.println("*\t\t\t\tMENU OPTIONS\t\t\t\t*");
            System.out.println("************************************************");
            System.out.println("\t1) Buy a seat");
            System.out.println("\t2) Cancel a seat");
            System.out.println("\t3) Find first available seat");
            System.out.println("\t4) Show seating plan");
            System.out.println("\t5) Print tickets information and total sales");
            System.out.println("\t6) Search ticket");
            System.out.println("\t0) Quit");
            System.out.println("************************************************");
            System.out.print("Please select an option: ");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();

                scanner.nextLine();

                switch (choice) {
                    case 1:
                        buySeat(seats, scanner);
                        break;
                    case 2:
                        cancelSeat(seats, scanner);
                        break;
                    case 3:
                        findFirstAvailableSeat(seats);
                        break;
                    case 4:
                        showSeatingPlan(seats);
                        break;
                    case 5:
                        printTicketsInfo();
                        break;
                    case 6:
                        search_ticket(seats,scanner);
                        break;
                    case 0:
                        System.out.println("Thank you for using the Seat Reservation System!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();

            }
        }
    }

    private static void printTicketsInfo() {
        if (ticketCount == 0) {
            System.out.println("No tickets have been sold during the session.");
            return;
        }

        double totalSales = 0;

        System.out.println("Tickets Sold during the Session:");
        for (int i = 0; i < ticketCount; i++) {
            soldTickets[i].printTicketInfo();
            totalSales += soldTickets[i].getPrice();
        }

        System.out.println("Total Sales: £" + totalSales);
    }

    private static void buySeat(char[][] seats, Scanner scanner) {
        while (true) {
            System.out.print("Enter the row letter (A, B, C, or D): ");
            char rowLetter = scanner.next().toUpperCase().charAt(0);


            if (rowLetter < 'A' || rowLetter > 'D') {
                System.out.println("Incorrect row letter. Please enter A, B, C, or D.");
                continue;
            }

            System.out.print("Enter the seat number: ");
            int seatNumber;
            try {
                seatNumber = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid seat number.");
                scanner.nextLine();
                return;
            }

            int rowIndex = rowLetter - 'A';

            // Check if the seat validation
            if (rowIndex >= 0 && rowIndex < seats.length && seatNumber >= 1 && seatNumber <= seats[rowIndex].length) {

                if (seats[rowIndex][seatNumber - 1] == 'O') {
                    seats[rowIndex][seatNumber - 1] = 'X';
                    scanner.nextLine();
                    System.out.print("Enter passenger name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter passenger surname: ");
                    String surname = scanner.nextLine();
                    System.out.print("Enter passenger email: ");
                    String email = scanner.nextLine();


                    Person passenger = new Person(name, surname, email);


                    Ticket ticket = new Ticket(rowLetter, seatNumber, passenger);
                    // Setting the ticket price
                    double price = calculateTicketPrice(rowLetter, seatNumber);
                    ticket.setPrice(price);

                    soldTickets[ticketCount++] = ticket;
                    ticket.save(price);
                    System.out.println("Seat " + rowLetter + seatNumber + " purchased successfully.");
                    break;

                } else {
                    System.out.println("Sorry, that seat is already taken.");
                }

            } else {
                System.out.println("Invalid input. Please enter a valid seat number.");
                scanner.nextLine();
            }
        }
    }
    private static double calculateTicketPrice(char rowLetter, int seatNumber) {
        double price;


        if (seatNumber >= 1 && seatNumber <= 5) {
            price = 200.0;
        } else if (seatNumber >= 6 && seatNumber <= 9) {
            price = 150.0;
        } else if (seatNumber >= 10 && seatNumber <= 14) {
            price = 180.0;
        } else {

            System.out.println("Invalid seat number.");
            return 0.0;
        }

        return price;
    }

    private static void cancelSeat(char[][] seats, Scanner scanner) {
        if (ticketCount == 0) {
            System.out.println("No tickets to cancel.");
            return;
        }

        char rowLetter;
        while (true) {
            System.out.print("Enter the row letter (A, B, C, or D) of the ticket to cancel: ");
            rowLetter = scanner.next().toUpperCase().charAt(0);
            if (rowLetter >= 'A' && rowLetter <= 'D') {
                break;
            } else {
                System.out.println("Invalid row letter. Please enter A, B, C, or D.");
            }
        }


        int rowIndex = rowLetter - 'A';
        int maxSeatsInRow = seats[rowIndex].length;

        System.out.print("Enter the seat number of the ticket to cancel: ");
        int seatNumber;
        while (true) {
            seatNumber = scanner.nextInt();
            if (seatNumber >= 1 && seatNumber <= maxSeatsInRow) {
                break;
            } else {
                System.out.println("Invalid seat number. Please enter a seat number between 1 and " + maxSeatsInRow + ".");
                System.out.print("Enter the seat number of the ticket to cancel: ");
            }
        }


        for (int i = 0; i < ticketCount; i++) {
            Ticket ticket = soldTickets[i];
            if (ticket.getRowLetter() == rowLetter && ticket.getSeatNumber() == seatNumber) {

                seats[rowIndex][seatNumber - 1] = 'O';

                soldTickets[i] = soldTickets[ticketCount - 1];
                soldTickets[ticketCount - 1] = null;
                ticketCount--;
                System.out.println("Ticket for seat " + rowLetter + seatNumber + " canceled successfully.");
                return;
            }
        }

        System.out.println("Ticket not found for seat " + rowLetter + seatNumber + ".");
    }



    private static void findFirstAvailableSeat(char[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'O') {
                    char rowLetter = (char) ('A' + i);
                    int seatNumber = j + 1;
                    System.out.println("First available seat is : " + rowLetter + seatNumber);
                    return;
                }
            }
        }
        System.out.println("No available seats.");
    }


    private static void showSeatingPlan(char[][] seats) {
        System.out.println("Seating Plan:");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }
    private static void search_ticket(char[][] seats, Scanner scanner) {
        char rowLetter;
        while (true) {
            System.out.print("Enter the row letter (A, B, C, or D): ");
            rowLetter = scanner.next().toUpperCase().charAt(0);
            if (rowLetter >= 'A' && rowLetter <= 'D') {
                break;
            } else {
                System.out.println("Invalid row letter. Please enter A, B, C, or D.");
            }
        }

        int rowIndex = rowLetter - 'A';
        int maxSeatsInRow = seats[rowIndex].length;

        int seatNumber;
        while (true) {
            System.out.print("Enter the seat number: ");
            seatNumber = scanner.nextInt();
            if (seatNumber >= 1 && seatNumber <= maxSeatsInRow) {
                break;
            } else {
                System.out.println("Invalid seat number. Please enter a seat number between 1 and " + maxSeatsInRow + ".");
            }
        }


        boolean found = false;
        for (int i = 0; i < ticketCount; i++) {
            Ticket ticket = soldTickets[i];
            if (ticket.getRowLetter() == rowLetter && ticket.getSeatNumber() == seatNumber) {
                ticket.printTicketInfo();
                found = true;
                break;


            }
        }

        if (!found) {
            System.out.println("This seat is available.");
        }
    }
}

