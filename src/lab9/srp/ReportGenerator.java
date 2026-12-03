package lab9.srp;

import java.util.List;

public class ReportGenerator {
    public int calculateSum(List<Integer> data) {
        return data.stream().mapToInt(Integer::intValue).sum();
    }

    public double calculateAverage(List<Integer> data) {
        if (data.isEmpty()) return 0;
        return (double) calculateSum(data) / data.size();
    }
}