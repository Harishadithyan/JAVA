import java.util.Scanner;

public class prac {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = input.nextLine();
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.nextLine();
        System.out.print("Enter section (single character): ");
        char section = input.nextLine().charAt(0);
        System.out.print("Promoted? (true/false): ");
        boolean promoted = input.nextBoolean();
        System.out.print("Enter a float value: ");
        float val = input.nextFloat();
        System.out.println("\nYou entered:");
        System.out.println("Name: " + name);
        System.out.println("Number: " + number);
        System.out.println("Section: " + section);
        System.out.println("Promoted: " + promoted);
        System.out.println("Float value: " + val);

        input.close();
    }
}
