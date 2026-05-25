import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Curtain {

    // Attributes
    private int id;
    private String colour;
    private double price;
    private String type;

    // Default Constructor
    Curtain() {
        id = 0;
        colour = "Unknown";
        price = 0.0;
        type = "Simple";
    }

    // Parameterized Constructor
    Curtain(int id, String colour, double price, String type) {
        this.id = id;
        this.colour = colour;
        this.price = price;
        this.type = type;
    }

    // Constructor Overloading
    Curtain(int id, String colour) {
        this.id = id;
        this.colour = colour;
        price = 0.0;
        type = "Not Given";
    }

    // Accessor (Getter) Methods
    public int getId() {
        return id;
    }

    public String getColour() {
        return colour;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    // Function to store object data in file
    public void storeInFile() {

        try {
            FileWriter fw = new FileWriter("CurtainData.txt", true);

            fw.write("Curtain ID: " + id + "\n");
            fw.write("Curtain Colour: " + colour + "\n");
            fw.write("Curtain Price: " + price + "\n");
            fw.write("Curtain Type: " + type + "\n");
            fw.write("---------------------------\n");

            fw.close();

            System.out.println("Data Stored Successfully in File.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Display Function
    public static void display(Curtain arr[]) {

        System.out.println("\nDisplaying Curtain Objects\n");

        for (Curtain c : arr) {

            System.out.println("Curtain ID: " + c.getId());
            System.out.println("Curtain Colour: " + c.getColour());
            System.out.println("Curtain Price: " + c.getPrice());
            System.out.println("Curtain Type: " + c.getType());

            System.out.println("-----------------------");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array of Objects
        Curtain arr[] = new Curtain[2];

        // Taking Input
        for (int i = 0; i < arr.length; i++) {

            System.out.println("\nEnter Data For Curtain " + (i + 1));

            System.out.print("Enter ID: ");
            int id = input.nextInt();

            input.nextLine();

            System.out.print("Enter Colour: ");
            String colour = input.nextLine();

            System.out.print("Enter Price: ");
            double price = input.nextDouble();

            input.nextLine();

            System.out.print("Enter Type: ");
            String type = input.nextLine();

            // Object Creation using Parameterized Constructor
            arr[i] = new Curtain(id, colour, price, type);

            // Store Object Data in File
            arr[i].storeInFile();
        }

        // Calling Display Function using Array
        Curtain.display(arr);

        input.close();
    }
}