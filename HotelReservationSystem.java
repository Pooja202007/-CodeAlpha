//HOTEL RESERVATION SYSTEM
import java.util.*;
import java.io.*;

class HotelReservation {

    static Scanner sc = new Scanner(System.in);

    static int[] roomNo = {101, 102, 103};
    static String[] roomType = {"Standard", "Deluxe", "Suite"};
    static boolean[] available = {true, true, true};

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelRoom();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }

    static void viewRooms() {
        System.out.println("\nRoom Details");
        System.out.println("--------------------------------");

        for (int i = 0; i < roomNo.length; i++) {
            System.out.println(
                    roomNo[i] + " | " +
                    roomType[i] + " | " +
                    (available[i] ? "Available" : "Booked"));
        }
    }

    static void bookRoom() {

        viewRooms();

        System.out.print("\nEnter Room Number: ");
        int room = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        for (int i = 0; i < roomNo.length; i++) {

            if (roomNo[i] == room) {

                if (available[i]) {

                    available[i] = false;

                    System.out.println("Payment Successful!");
                    System.out.println("Booking Confirmed.");

                    try {
                        FileWriter fw = new FileWriter("bookings.txt", true);
                        fw.write("Name: " + name +
                                ", Room: " + roomNo[i] +
                                ", Type: " + roomType[i] + "\n");
                        fw.close();
                    } catch (Exception e) {
                        System.out.println("File Error");
                    }

                    return;
                } else {
                    System.out.println("Room Already Booked!");
                    return;
                }
            }
        }

        System.out.println("Invalid Room Number!");
    }

    static void cancelRoom() {

        System.out.print("Enter Room Number to Cancel: ");
        int room = sc.nextInt();

        for (int i = 0; i < roomNo.length; i++) {

            if (roomNo[i] == room) {

                if (!available[i]) {
                    available[i] = true;
                    System.out.println("Reservation Cancelled.");
                } else {
                    System.out.println("Room is not booked.");
                }

                return;
            }
        }

        System.out.println("Invalid Room Number!");
    }
}