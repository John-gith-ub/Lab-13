import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Main {

    public static void main(String[] args) {
        /// Creates a queue to store train riders
        Queue<Rider> queue = new Queue<>();
        /// Reads the lines of information from the file and adds them to the queue
        /// as riders
        try (Scanner file = new Scanner(new File("riders.txt"));
                PrintWriter output = new PrintWriter("output.txt")) {
            /// Reads number of seats from the file
            int seats = file.nextInt();
            /// check if number of seats is valid
            // and prints an error message if
            // the number of seats is invalid and returns
            if (seats <= 0) {
                System.err.println("The train must have at least one seat.");
                return;
            }
            /// Reads the riders from the current file line and adds them to the queue
            /// as either a group number or group size depending on their position in
            /// the line
            while (file.hasNextInt()) {
                int groupNumber = file.nextInt();
                int groupSize = file.nextInt();
                /// Checks if the group size is valid and prints an error message if it is not
                if (groupSize <= 0 || groupSize > seats) {
                    System.err.println("Invalid size for group " + groupNumber
                            + ": group size must be between 1 and " + seats + ".");
                    return;
                }
                /// Creates a new Rider object and adds it to the queue
                Rider rider = new Rider(groupNumber, groupSize);
                queue.enqueue(rider);
            }
            /// Prints the header for the output file
            output.println("Lab 14: My Roller Coaster");
            output.printf("%-10s %-10s %s%n", "Number", "Count", "Group ID-Count");
            /// Processes the queue and prints the output for each train
            int trainNumber = 1;
            /// Processes the queue until it is empty
            while (!queue.isEmpty()) {
                int occupiedSeats = 0;
                StringBuilder groupDetails = new StringBuilder();
                /// Processes the queue until the train is full or there are no more riders
                while (!queue.isEmpty()) {
                    /// Peeks at the next rider in the queue to check if they can fit in the
                    /// remaining seats
                    Rider next = queue.peek();
                    if (next.groupSize > seats - occupiedSeats) {
                        break;
                    }
                    /// Dequeues the rider and appends their details to the groupDetails string
                    Rider rider = queue.dequeue();
                    if (groupDetails.length() > 0) {
                        groupDetails.append(", ");
                    }
                    /// Appends the group ID and size to the groupDetails string
                    groupDetails.append(rider.id).append("-").append(rider.groupSize);
                    occupiedSeats += rider.groupSize;
                }
                /// Prints the output for the current train
                output.printf("%-10d %-10d %s%n", trainNumber, occupiedSeats, groupDetails);
                trainNumber++;
            }
            /// Catches the FileNotFoundException if the riders.txt or output.txt files
            /// cannot be opened
        } catch (FileNotFoundException e) {
            System.err.println("Could not open riders.txt or output.txt");
        }
    }

    /// Inner class to represent a rider
    private static class Rider {
        private final int id;
        private final int groupSize;

        /// Constructor for the Rider class
        Rider(int id, int groupSize) {
            this.id = id;
            this.groupSize = groupSize;
        }

        /// Returns a string representation of the Rider object
        @Override
        public String toString() {
            return "Group " + id + " (" + groupSize + " people)";
        }
    }
}
