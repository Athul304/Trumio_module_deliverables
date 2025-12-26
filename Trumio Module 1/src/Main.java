import java.util.*;
public class Main {
    public static void main(String[] args) {
    List<Customer> list= new ArrayList<Customer>();
        System.out.println("Added Customers To The List.");
    list.add(new Customer(101,"Arun","Arun@gmail.com",true));
    list.add(new Customer(105,"Sanjay","Sanjay@yahoo.com",false));
    list.add(new Customer(117,"Aswin","Aswin@gmail.com",true));
    list.add(new Customer(156,"Vishal","Vishal@gmail.com",false));
    list.add(new Customer(129,"Nikhil","Nikhil@gmail.com",true));
    list.stream().filter(Customer::isActive).forEach(System.out::println);
        System.out.println("------------------------------------------------");
        System.out.println("Querying the List based on Customer Name.");
    String query="arun";
    List<Customer> result= list.
            stream(). filter(c -> c.getName().equalsIgnoreCase(query)).toList();

    result.forEach(System.out::println);
        System.out.println("------------------------------------------------");
        System.out.println("Sorted List:");
        List<Customer> sor= list.stream().
                sorted(Comparator.comparing(Customer::getName)).toList();
        sor.forEach(System.out::println);
        System.out.println("------------------------------------------------");

        list.stream().filter(n->n.getEmail().contains("yahoo")).forEach(System.out::println);
        System.out.println("------------------------------------------------");
        list.stream().sorted(Comparator.comparing(Customer::getId)).toList().forEach(System.out::println);

    }
    }
