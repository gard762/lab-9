package lab9.srp;

import java.util.List;

public class ReportManager {
    private final ReportGenerator generator = new ReportGenerator();
    private final ReportFormatter formatter = new ReportFormatter();
    private final ReportSaver saver = new ReportSaver();

    public void generateReport(List<Integer> data) {
        int sum = generator.calculateSum(data);
        double avg = generator.calculateAverage(data);
        String reportText = formatter.format(sum, avg);
        System.out.print(reportText);
        saver.saveToFile(reportText);
    }
}