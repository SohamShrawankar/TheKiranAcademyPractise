/* QUESTION Task :- Create new core java project -- 

* Create Customer class - cid, name, mob;
* Create ProductOrder class - poid, productname, cost;

* create ZomotoApp-- main() method

	> create List <ProductOrder> menucard = new
		--add 10 ProductOrders in menucard. 

	> create Customer object = new
		> create List <ProductOrder> CustomerOrder  = new
		--add 2..3 ProductOrders from menucard List.
	
	> Map <Customer , List <ProductOrder>>   = 
 	
	> Display the Details of Customer with his ProductOrder.
			
	> add same another 2 customer details with their orderList..
	> print all details of customer with order..
	*/  

Customers.java
  package ZomatoApp;

public class Customers {

    public Customers(String cname, long mob, int cid) {
        this.cname = cname;
        this.mob = mob;
        this.cid = cid;
    }

    public long getMob() {
        return mob;
    }

    public void setMob(long mob) {
        this.mob = mob;
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    @Override
    public String toString() {
        return "Customers{" +
                "cid=" + cid +
                ", cname='" + cname + '\'' +
                ", mob=" + mob +
                '}';
    }

    int cid ;
    String cname ;
    long mob ;
}


ProductOrders.java

  package ZomatoApp;

public class ProductOrders {



    public ProductOrders(int p_id, String p_name, double cost) {
        this.p_id = p_id;
        this.p_name = p_name;
        this.cost = cost;
    }

    public int getP_id() {
        return p_id;
    }

    public void setP_id(int p_id) {
        this.p_id = p_id;
    }

    public String getP_name() {
        return p_name;
    }

    public void setP_name(String p_name) {
        this.p_name = p_name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "ProductOrders{" +
                "p_id=" + p_id +
                ", p_name='" + p_name + '\'' +
                ", cost=" + cost +
                '}';
    }

    int p_id ;
    String p_name ;
    double cost ;
}

Main.java 

  package ZomatoApp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args){

        List<ProductOrders> menucard = new ArrayList<>() ;

        ProductOrders l1 = new ProductOrders(1, "Laptop", 150);
        ProductOrders l2 = new ProductOrders(2, "Mouse", 250);
        ProductOrders l3 = new ProductOrders(3, "Keyboard", 500);
        ProductOrders l4 = new ProductOrders(4, "Monitor", 800);
        ProductOrders l5 = new ProductOrders(5, "Headphones", 600);
        ProductOrders l6 = new ProductOrders(6, "Speaker", 700);
        ProductOrders l7 = new ProductOrders(7, "Webcam", 450);
        ProductOrders l8 = new ProductOrders(8, "Pendrive", 300);
        ProductOrders l9 = new ProductOrders(9, "Charger", 350);
        ProductOrders l10 = new ProductOrders(10, "Printer", 900);

        menucard.addAll(List.of(l1, l2, l3, l4, l5,
                l6, l7, l8, l9, l10));

      /*  for(ProductOrders m : menucard){
            System.out.println( "Product_id :" + m.getP_id() + " | " + "Product_name :" + m.getP_name() + " | " + " Product_cost :" + m.getCost()) ;
        }*/

        List<Customers> customerorders = new ArrayList<>() ;
        Customers c1 = new Customers("Soham", 98765432 , 101);
        Customers c2 = new Customers("Himanshu", 98765432 , 102);
        Customers c3 = new Customers("Advait", 98765432 , 103);

       customerorders.addAll(List.of(c1,c2,c3));

        Map<Customers , List<ProductOrders>> map = new HashMap<>() ;

        map.put(c1, List.of(l1));
        map.put(c2, List.of(l4));
        map.put(c3, List.of(l7));

        for (Map.Entry<Customers, List<ProductOrders>> entry : map.entrySet()) {

            Customers c = entry.getKey();

            System.out.println("Customer ID : " + c.getCid());
            System.out.println("Customer Name : " + c.getCname());
            System.out.println("Mobile : " + c.getMob());

            System.out.println("----- Ordered Products -----");

            for (ProductOrders p : entry.getValue()) {
                System.out.println("Product ID : " + p.getP_id() +
                        " | Product Name : " + p.getP_name() +
                        " | Cost : " + p.getCost());
            }

            System.out.println("----------------------------");
        }

    }
}
