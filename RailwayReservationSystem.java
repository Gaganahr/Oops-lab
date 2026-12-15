import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    
    private boolean[] seats = new boolean[5];

    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > 5) {
            throw new IllegalArgumentException(
                "Invalid seat number! Please enter a seat between 1 and 5."
            );
        }

        int index = seatNumber - 1;

        if (seats[index]) {
            throw new SeatAlreadyBookedException(
                "Seat number " + seatNumber + " is already booked. Please choose another seat."
            );
        }

        seats[index] = true;
        System.out.println("Success: Seat number " + seatNumber + " has been reserved.");
    }
}


public class RailwayReservationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Reservation reservation = new Reservation();

        System.out.println("=== Railway Reservation Management System ===");
        System.out.print("\nEnter seat number to reserve (1-5) or 0 to exit: ");

        try {
            int seatNumber = scanner.nextInt();

            if (seatNumber == 0) {
                System.out.println("Exiting reservation system...");
            } else {
                
                reservation.reserveSeat(seatNumber);
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Seat Error: " + e.getMessage());

        } catch (SeatAlreadyBookedException e) {
            System.out.println("Booking Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());

        } finally {
            System.out.println("Status: Transaction attempt completed.");
        }

        scanner.close();
    }
}
