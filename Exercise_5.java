import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exercise_5 {

    public static void main(String[] args) {
        // HashMap declaration and filling
        Map<String, Double> studentGpas = new HashMap<>();
        studentGpas.put("Habil", 1.7);
        studentGpas.put("Qabil", 2.5);
        studentGpas.put("Babil", 3.3);
        studentGpas.put("Kamil", 3.9);
        studentGpas.put("Amil", 2.7);
        studentGpas.put("Sahil", 3.9);

        // Finding highest:
        System.out.println("Students with highest GPA: " + findHighestGpaStudents(studentGpas));

        // Average gpa:
        System.out.println("Average GPA: " + findAverageGpa(studentGpas));

        // Students having less gpa than average:
        System.out.println("Students having less gpa than average: " + findStudentsLessGpaThanAverage(studentGpas));

    }

    private static int findStudentsLessGpaThanAverage(Map<String, Double> studentGpas) {
        int cnt = 0;
        double average = findAverageGpa(studentGpas);
        for (Map.Entry<String, Double> entry : studentGpas.entrySet()) {
            if (entry.getValue() < average) {
                ++cnt;
            }
        }
        return cnt;
    }

    private static double findAverageGpa(Map<String, Double> studentGpas) {
        double sum = 0;
        for (double gpa : studentGpas.values()) {
            sum += gpa;
        }
        return sum/studentGpas.size();
    }

    private static List<String> findHighestGpaStudents(Map<String, Double> studentGpas) {
        List<String> students = new ArrayList<>();
        double maximum = 0;
        for(Map.Entry<String, Double> entry : studentGpas.entrySet()) {
            if(entry.getValue() > maximum) {
                students.clear();
                maximum = entry.getValue();
                students.add(entry.getKey());
            } else if(entry.getValue() == maximum) {
                students.add(entry.getKey());
            }
        }
        return students;
    }

}
