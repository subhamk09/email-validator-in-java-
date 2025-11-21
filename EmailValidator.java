import java.io.*;
import java.util.*;
import java.util.regex.*;

public class EmailValidator {
    public static void main(String[] args) {

        String inputFile = "emails_raw.txt";
        String outputFile = "emails_clean.txt";

        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(emailRegex);

        try (
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))
        ) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) 
                    continue;

                Matcher m = pattern.matcher(line);

                if (m.matches()) {
                    bw.write(line);
                    bw.newLine();
                } else {
                    System.out.println("Invalid email: " + line);
                }
            }

            System.out.println("Cleaning complete! Valid emails saved to emails_clean.txt");

        } catch (IOException e) {
            System.out.println("Error reading/writing file: " + e.getMessage());
        }

        searchDomain(outputFile);
    }

    public static void searchDomain(String fileName) {

        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter domain to search (e.g., gmail.com): ");
        String domain = sc.nextLine().trim();

        int lineNumber = 1;
        boolean found = false;

        System.out.println("\nMatching emails:");

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.endsWith(domain)) {
                    System.out.println("Line " + lineNumber + ": " + line);
                    found = true;
                }
                lineNumber++;
            }

            if (!found) {
                System.out.println("No emails found with domain " + domain);
            }

        } catch (IOException e) {
            System.out.println("Error searching file: " + e.getMessage());
        }
        sc.close();
    }
}
