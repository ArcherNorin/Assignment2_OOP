import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void printData(Iterable<Person> iter) {
        for (Payable p : iter) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", p, p.getPaymentAmount());
        }
    }

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Employee("George", "Harrison", "Developer", 50000.00));
        people.add(new Student("Ringo", "Starr", 2.40));
        people.add(new Student("Paul", "McCartney", 3.50));

        Collections.sort(people);
        printData(people);
    }
}