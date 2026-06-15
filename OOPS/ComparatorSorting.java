import java.util.*;

class Person {
    String name;
    int age;
    double weight;

    public Person(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Person{name='" + name +
                "', age=" + age +
                ", weight=" + weight + "}";
    }
}

public class ComparatorSorting {

    public static void main(String[] args) {

        List<Person> people = new ArrayList<>(Arrays.asList(
                new Person("Charlie", 35, 80.0),
                new Person("Alice", 30, 65.5),
                new Person("Bob", 25, 75.0)
        ));

        // Sort by Age
        Comparator<Person> ageComparator =
                (p1, p2) -> p1.age - p2.age;

        Collections.sort(people, ageComparator);

        System.out.println("Sorted by Age:");
        System.out.println(people);

        // Sort by Name
        Comparator<Person> nameComparator =
                (p1, p2) -> p1.name.compareTo(p2.name);

        Collections.sort(people, nameComparator);

        System.out.println("\nSorted by Name:");
        System.out.println(people);

        // Sort by Weight
        Comparator<Person> weightComparator =
                (p1, p2) -> Double.compare(p1.weight, p2.weight);

        Collections.sort(people, weightComparator);

        System.out.println("\nSorted by Weight:");
        System.out.println(people);
    }
}