import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileInspector {

    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec = "";

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try {
            File workingDirectory = new File(System.getProperty("user.dir") + "/src");
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                InputStream in = new BufferedInputStream(Files.newInputStream(file));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                System.out.println("--- Echoing File Contents ---");

                while (reader.ready()) {
                    rec = reader.readLine();
                    lineCount++;

                    System.out.println(rec);

                    charCount += rec.length();

                    if (!rec.trim().isEmpty()) {
                        String[] words = rec.trim().split("\\s+");
                        wordCount += words.length;
                    }
                }
                reader.close();

                System.out.println("\n--- Summary Report ---");
                System.out.println("File Name:            " + selectedFile.getName());
                System.out.println("Number of Lines:      " + lineCount);
                System.out.println("Number of Words:      " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } else {
                System.out.println("No file was selected. Please run the program again.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Error: An I/O exception occurred!");
            e.printStackTrace();
        }
    }
}
