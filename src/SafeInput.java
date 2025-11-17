import java.util.Scanner;
public class SafeInput {


    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean done = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                done = true;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean done = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                done = true;
            } else {
                System.out.println("Invalid input. Please enter a decimal number.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        boolean done = false;
        do {
            retInt = getInt(pipe, prompt + " [" + low + " - " + high + "]");
            if (retInt >= low && retInt <= high) {
                done = true;
            } else {
                System.out.println("Input out of range. Please enter an integer between " + low + " and " + high + ".");
            }
        } while (!done);
        return retInt;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean isYes = false;
        boolean done = false;
        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim().toUpperCase();
            if (response.equals("Y")) {
                isYes = true;
                done = true;
            } else if (response.equals("N")) {
                isYes = false;
                done = true;
            } else {
                System.out.println("Invalid input. Please enter 'Y' or 'N'.");
            }
        } while (!done);
        return isYes;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retString = "";
        boolean done = false;
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
            if (retString.matches(regEx)) {
                done = true;
            } else {
                System.out.println("Input does not match the required format. Please try again.");
            }
        } while (!done);
        return retString;
    }
}