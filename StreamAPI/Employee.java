/* You are given an Employee class containing three variables:
int id;
String name;
double salary;


Create a parameterized constructor and the required getter methods.
Given data
List<Employee> employees = Arrays.asList(
    new Employee(101, "Soham", 45000),
    new Employee(102, "Advait", 75000),
    new Employee(103, "Aryan", 55000),
    new Employee(104, "Tauhid", 35000),
    new Employee(105, "Rahul", 85000),
    new Employee(106, "Amit", 65000)
);


Task
Using a single Stream API pipeline:
1. Select employees earning more than ₹50,000.
2. Sort them by salary in descending order.
3. Select the top three highest-paid employees.
4. Extract only their names.
5. Convert their names into uppercase.
6. Print the result. */ 

package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Employee {

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    int id;
    String name;
    double salary;

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(101, "Soham", 45000),
                new Employee(102, "Advait", 75000),
                new Employee(103, "Aryan", 55000),
                new Employee(104, "Tauhid", 35000),
                new Employee(105, "Rahul", 85000),
                new Employee(106, "Amit", 65000)
        );

        employees.stream()
                .filter(name -> name.getSalary() > 50000)
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3)
                .map(name -> name.getName().toUpperCase())
                .forEach(System.out::println);
    }
}
