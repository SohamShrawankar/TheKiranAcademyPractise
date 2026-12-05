
package Package3;
import java.util.ArrayList;
import java.util.List;

public class Employee {

   private int emp_id ;

    public int getEmp_id() {
        return emp_id;
    }

    public void setEmp_id(int emp_id) {
        this.emp_id = emp_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    private String name ;
   private String role ;
   private double salary ;

   Employee(int emp_id, String name , String role , double salary){
       this.emp_id = emp_id;
       this.name = name;
       this.role = role;
       this.salary = salary;
   }
    @Override
    public String toString() {
        return emp_id + " " + name + " " + role + " " + salary;
    }

    public static void main(String[] args){
       Employee e1 = new Employee(101 , "Soham" , "Developer" , 10000);
       Employee e2 = new Employee(102 , "Advait" , "Tester" , 20000);
       Employee e3 = new Employee(103 , "Aryan" , "Developer" , 30000);
       Employee e4 = new Employee(104 , "Raghav" , "Tester" , 40000);
       Employee e5 = new Employee(105 , "Tauhid" , "Developer" , 50000);

       ArrayList<Employee> arr = new ArrayList<>();

        arr.add(e1) ;
        arr.add(e2) ;
        arr.add(e3) ;
        arr.add(e4) ;
        arr.add(e5) ;

       //Printing all the employees
        for(Employee e: arr){
            System.out.println("Employee id: " + e.getEmp_id() + " ,Name: " + e.getName() + " ,Role: " + e.getRole() + " ,Salary: " + e.getSalary());
        }
       //Employees with role as tester
        for(Employee e: arr){
            if(e.getRole().equals("Tester")){
                System.out.println(e) ;
            }
        }
      // Employees with salary greater than 20k
        for(Employee e: arr){
            if(e.getSalary() > 20000){
                System.out.println(e) ;
            }
        }
        //Salary increment

        for (Employee e : arr) {
            if (e.getSalary() < 10000) {
                e.setSalary(e.getSalary() * 1.10);
            } else if (e.getSalary() <= 20000) {
                e.setSalary(e.getSalary() * 1.15);
            } else {
                e.setSalary(e.getSalary() * 1.20);
            }
            System.out.println(e) ;
        }

    }
}
