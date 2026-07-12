import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);

        int number;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int positive = 0;
        int negative = 0;
        int zero = 0;
        char choice;

        do {
            System.out.print("Enter a number: ");
            number = scn.nextInt();

            // Find largest number
            if (number > max) {
                max = number;
            }

            // Find smallest number
            if (number < min) {
                min = number;
            }

            // Count positive, negative, and zero
            if (number > 0) {
                positive++;
            } else if (number < 0) {
                negative++;
            } else {
                zero++;
            }

            System.out.print("Do you want to continue (y/n)? ");
            choice = scn.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("\n========= Result =========");
        System.out.println("Largest Number : " + max);
        System.out.println("Smallest Number: " + min);
        System.out.println("Positive Count : " + positive);
        System.out.println("Negative Count : " + negative);
        System.out.println("Zero Count     : " + zero);

        scn.close();
    }
}