import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;

public class Main {

    public static void main(String[] args) throws IOException {

        // Step 1: Create an array
        int[] salaries = {30000, 45000, 50000, 60000, 75000};

        // Step 2: Create Gson
        Gson gson = new Gson();

        // Step 3: Export array to JSON
        FileWriter writer = new FileWriter("employees.json");

        gson.toJson(salaries, writer);

        writer.close();

        System.out.println("Employees exported successfully!");

        // Step 4: Import array from JSON
        FileReader reader = new FileReader("employees.json");

        int[] importedSalaries = gson.fromJson(reader, int[].class);

        reader.close();

        // Step 5: Display imported array
        System.out.println("\nImported employee salaries:");

        for (int salary : importedSalaries) {
            System.out.println(salary);
        }

    }
}
