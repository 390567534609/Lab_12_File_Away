import java.util.Scanner;
public class SafeInput {
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                valid = true;
            } else {
                System.out.println("invalid input Please enter an integer.");
                pipe.next();
            }
            pipe.nextLine();
        } while (!valid);
        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a double.");
                pipe.next();
            }
            pipe.nextLine();
        } while (!valid);
        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                if (retInt >= low && retInt <= high) {
                    valid = true;
                } else {
                    System.out.println("Error: Input must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                pipe.next();
            }
            pipe.nextLine();
        } while (!valid);
        return retInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retDouble = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                if (retDouble >= low && retDouble <= high) {
                    valid = true;
                } else {
                    System.out.println("Error: Input must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Invalid input. Please enter a double.");
                pipe.next();
            }
            pipe.nextLine();
        }
        while (!valid);
        return retDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean valid = false;
        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().trim().toUpperCase();
            if (response.equals("Y")) {
                return true;
            } else if (response.equals("N")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'Y' or 'N'.");
            }
        } while (!valid);
        return false;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retString = "";
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
            if (retString.matches(regEx)) {
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a string that matches the pattern: " + regEx);
            }
        } while (!valid);
        return retString;
    }

    public static void prettyHeader(String msg) {
        int totalWidth = 60;
        int middleStars = 3;
        for (int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();
        for (int i = 0; i < middleStars; i++) {
            System.out.print("*");
        }
        int totalSpaces = (totalWidth - (middleStars * 2)) - msg.length();
        int leftSpaces = (totalSpaces / 2);
        int rightSpaces = totalSpaces - leftSpaces;

        for (int i = 0; i < leftSpaces; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightSpaces; i++) {
            System.out.print(" ");
        }
        for (int i = 0; i < middleStars; i++) {
            System.out.print("*");
        }
        System.out.println();
        for (int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public static double getAverage(int[] values) {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        return (double) sum / values.length;
    }
}