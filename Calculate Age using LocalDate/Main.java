import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your birthdate (yyyy-mm-dd): ");
        String dob = sc.nextLine();

        LocalDate birthDate = LocalDate.parse(dob);
        LocalDate today = LocalDate.now();

        Period age = Period.between(birthDate, today);

        System.out.println("Your age is: "
                + age.getYears() + " years, "
                + age.getMonths() + " months, and "
                + age.getDays() + " days.");

        sc.close();
    }
}