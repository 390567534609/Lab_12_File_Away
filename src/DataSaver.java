import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class DataSaver {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        boolean done = false;

        System.out.println("--- Enter Data Records ---");

        while (!done) {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String lastName  = SafeInput.getNonZeroLenString(in, "Enter Last Name");
            String idNumber  = SafeInput.getRegExString(in, "Enter ID Number (6 digits)", "^\\d{6}$");
            String email     = SafeInput.getNonZeroLenString(in, "Enter Email");
            int yob          = SafeInput.getRangedInt(in, "Enter Year of Birth", 1000, 9999);

            String record = String.format("%s, %s, %s, %s, %d", firstName, lastName, idNumber, email, yob);
            records.add(record);

            done = !SafeInput.getYNConfirm(in, "Do you want to add another record?");
        }

        System.out.println();
        String fileName = SafeInput.getNonZeroLenString(in, "Enter the file name to save as (without extension)");
        fileName += ".csv";

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\" + fileName);

        try {
            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

            for (String rec : records) {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("\nData successfully written to: " + file.toString());
        } catch (IOException e) {
            System.out.println("Error writing to file!");
            e.printStackTrace();
        }
    }
}