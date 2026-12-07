/*Create a Product class with the following variables:
Variable	Data type
productId	int
productName	String
price	double

Your tasks
1. Create a Product class.
        2. Declare the three instance variables.
3. Create a parameterized constructor.
        4. Implement Comparable<Product>.
        5. Override the compareTo() method to sort products by price in ascending order (lowest price first).
        6. Create an ArrayList<Product> in the main method.
7. Add these products:
ID	Product	Price
101	Laptop	55000
        102	Mouse	500
        103	Keyboard	1500
        104	Monitor	12000

        8. Use Collections.sort() to sort the products.
        9. Print all product details.*/

import java.util.* ;

public class Product implements Comparable<Product> {
    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    @Override
    public int compareTo(Product p) {
        return Double.compare(this.price, p.price);
    }


    public static void main(String[] args) {

        ArrayList<Product> list = new ArrayList<>();

        Product p1 = new Product(101, "Laptop", 55000.00);
        Product p2 = new Product(102, "Mouse", 500.00);
        Product p3 = new Product(103, "Keyboard", 1500.00);
        Product p4 = new Product(104, "Monitor", 12000.00);


        list.add(p1);
        list.add(p2);
        list.add(p3);
        list.add(p4);

        Collections.sort(list);
        for( Product p :list){
            System.out.println("Pid: " + p.productId + "Pname: " + p.productName + "Pprice: " + p.price);
        }
    }
}
