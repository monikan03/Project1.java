import java.util.Scanner;

class Ride {
    private int rideId;
    private String pickup;
    private String drop;
    private double fare;

    public Ride(int rideId, String pickup, String drop, double fare) {
        this.rideId = rideId;
        this.pickup = pickup;
        this.drop = drop;
        this.fare = fare;
    }

    public int getRideId() {
        return rideId;
    }

    public String getPickup() {
        return pickup;
    }

    public String getDrop() {
        return drop;
    }

    public double getFare() {
        return fare;
    }

    @Override
    public String toString() {
        return "Ride ID: " + rideId + ", Pickup: " + pickup + ", Drop: " + drop + ", Fare: " + fare;
    }
}

class Node {
    Ride ride;
    Node next;

    Node(Ride ride) {
        this.ride = ride;
        this.next = null;
    }
}

class RideHistory {
    private Node head;
    private Node tail;

    public RideHistory() {
        head = null;
        tail = null;
    }

    public void addRide(Ride r) {
        Node node = new Node(r);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        System.out.println("Ride added successfully.");
    }

    public void deleteLastRide() {
        if (head == null) {
            System.out.println("No rides to cancel.");
            return;
        }

        if (head == tail) {
            System.out.println("Canceled ride: " + head.ride);
            head = null;
            tail = null;
            return;
        }

        Node current = head;
        while (current.next != tail) {
            current = current.next;
        }
        System.out.println("Canceled ride: " + tail.ride);
        current.next = null;
        tail = current;
    }

    public void displayRides() {
        if (head == null) {
            System.out.println("No rides in history.");
            return;
        }

        System.out.println("\nRide History:");
        Node current = head;
        while (current != null) {
            System.out.println(current.ride);
            current = current.next;
        }
    }

    public void searchRide(String location) {
        if (head == null) {
            System.out.println("No rides to search.");
            return;
        }

        Node current = head;
        boolean found = false;
        System.out.println("\nSearch Results for location: " + location);
        while (current != null) {
            if (current.ride.getPickup().equalsIgnoreCase(location)
                    || current.ride.getDrop().equalsIgnoreCase(location)
                    || current.ride.getPickup().toLowerCase().contains(location.toLowerCase())
                    || current.ride.getDrop().toLowerCase().contains(location.toLowerCase())) {
                System.out.println(current.ride);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("No rides found for the given location.");
        }
    }

    public void reverseHistory() {
        if (head == null || head.next == null) {
            System.out.println("Ride history has 0 or 1 ride; no reversal needed.");
            return;
        }

        Node previous = null;
        Node current = head;
        Node nextNode;

        while (current != null) {
            nextNode = current.next;
            current.next = previous;
            previous = current;
            current = nextNode;
        }

        tail = head;
        head = previous;
        System.out.println("Ride history reversed. Latest ride is now shown first.");
    }
}

public class day10miniproject {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RideHistory history = new RideHistory();
        int choice = -1;

        do {
            System.out.println("\n--- Ride Booking History System ---");
            System.out.println("1. Add a new ride");
            System.out.println("2. Cancel last ride");
            System.out.println("3. View all rides");
            System.out.println("4. Search ride by location");
            System.out.println("5. Reverse ride history");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Ride ID: ");
                    int rideId;
                    try {
                        rideId = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid Ride ID. Please enter a numeric value.");
                        break;
                    }
                    System.out.print("Enter Pickup location: ");
                    String pickup = scanner.nextLine();
                    System.out.print("Enter Drop location: ");
                    String drop = scanner.nextLine();
                    System.out.print("Enter Fare: ");
                    double fare;
                    try {
                        fare = Double.parseDouble(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid fare. Please enter a numeric value.");
                        break;
                    }
                    history.addRide(new Ride(rideId, pickup, drop, fare));
                    break;
                case 2:
                    history.deleteLastRide();
                    break;
                case 3:
                    history.displayRides();
                    break;
                case 4:
                    System.out.print("Enter location to search: ");
                    String location = scanner.nextLine();
                    history.searchRide(location);
                    break;
                case 5:
                    history.reverseHistory();
                    break;
                case 6:
                    System.out.println("Exiting system.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        scanner.close();
    }
}