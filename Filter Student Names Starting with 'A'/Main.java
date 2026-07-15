import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> students = Arrays.asList(
                "Aman",
                "Rahul",
                "Anjali",
                "Karan",
                "Akash",
                "Priya",
                "Ajay",
                "Riya",
                "Arjun",
                "Neha"
        );

        System.out.println("Students eligible for special gifts:");

        students.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);

    }
}