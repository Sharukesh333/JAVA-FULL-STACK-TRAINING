import java.util.Arrays;
import java.util.List;

// FUNCTIONAL INTERFACE WITHOUT LAMBDA EXPRESSION

// interface Calculator{
//     int calculate(int a,int b);
// }
// class Add implements Calculator {
//     public int calculate(int a, int b) {
//         return a + b;
//     }
// }

public class InheritanceMain {
    public static void main(String[] args) {
        // Calculator calc = new Add();
        // int ans = calc.calculate(5, 4);
        // System.out.println(ans);
        // }
        // }

        // FUNCTIONAL INTERFACE USING LAMBDA EXPRESION

        // interface Calculator{
        // int calculate(int a,int b);
        // }

        // public class Main {
        // public static void main(String[] args) {
        // Calculator calc = (a,b)->a+b;
        // int ans = calc.calculate(5, 5);
        // System.out.println(ans);
        // }
        // }

        // FUNCTIONAL INTERFACE PACKAGES

        // public class Main {
        // public static void main(String[] args) {
        // // PREDICATE
        // Predicate<Integer> iseven = n -> n % 2 == 0;
        // System.out.println("The no is even:" + iseven.test(5));

        // // FUNCTION
        // Function<String, Integer> len = str -> str.length();
        // System.out.println("Length:" + len.apply("Sharuk"));

        // // CONSUMER
        // Consumer<String> add = str -> System.out.println("Merged String: Sharuk " +
        // str);
        // add.accept("Alcaraz");

        // // SUPPLIER
        // Supplier<String> sup = () -> "Hello Springboot";
        // System.out.println(sup.get());

        List<Employee> employee = Arrays.asList(
                new Employee(1, "Rohit", 50000),
                new Employee(1, "Rahul", 60000),
                new Employee(1, "Ramesh", 55000));
        employee.stream()
                .filter(e -> e.getSal() > 50000)
                .forEach(e -> System.out.println(
                        e.getName() + " " + e.getSal()));
    }
}

class Employee {
    private int id;
    private String name;
    private int sal;

    public Employee(int id, String name, int sal) {
        this.id = id;
        this.name = name;
        this.sal = sal;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSal() {
        return sal;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSal(int sal) {
        this.sal = sal;
    }

}