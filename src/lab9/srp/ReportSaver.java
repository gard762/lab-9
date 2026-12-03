package lab9.srp;

import java.io.FileWriter;
import java.io.IOException;

public class ReportSaver {
    public void saveToFile(String content) {
        try (FileWriter writer = new FileWriter("report.txt")) {
            writer.write(content);
            System.out.println("Report saved to report.txt");
        } catch (IOException e) {
            System.out.println("Error writing report file: " + e.getMessage());
        }
    }
}