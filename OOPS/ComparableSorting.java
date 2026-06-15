import java.util.*;

class Person implements Comparable<Person> {
    String name;
    int age;
    double weight;

    public Person(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    @Override
    public int compareTo(Person p) {
        return this.age - p.age; // sort by age
    }

    @Override
    public String toString() {
        return "Person [name=" + name +
                ", age=" + age +
                ", weight=" + weight + "]";
    }
}
public class ComparableSorting {
    public static void main(String[] args) {

        List<Person> people = new ArrayList<>(Arrays.asList(
                new Person("Alice", 30, 65.5),
                new Person("Bob", 25, 75.0),
                new Person("Charlie", 35, 80.0)));

        System.out.println("Original people list: " + people);

        Collections.sort(people);
        System.out.println("Sorted people list: " + people);
    }
}