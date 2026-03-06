package OrderProcessingSystem;

import java.util.ArrayList;
import java.util.List;

public class User {
    public static void main(String[] args) {
        List<Order> order = new ArrayList<>();
        order.add(new Order(101,"Piyush",1200,"ONLINE"));
        order.add(new Order(102,"Piyush",12000,"OFFLINE"));
        order.add(new Order(103,"Piyush",7000,"ONLINE"));
        order.add(new Order(104,"Piyush",9000,"OFFLINE"));
        order.add(new Order(105,"Piyush",200,"ONLINE"));

        var revenue = order.stream().mapToInt(i -> i.amount()).sum();
        System.out.println("Total Revenue: "+revenue);
        System.out.println();

        var premiumOrders = order.stream().filter(x -> x.amount()>5000).toList();
        for(Order x: premiumOrders){
            System.out.println("OrderID: "+x.id()+", OrderAmount: "+x.amount()+", orderType: "+ x.type());
        }
        System.out.println(

        );

        for (Order x: order){
            switch (x.type()){
                case "ONLINE" -> System.out.println("OrderID: "+x.id()+", OrderType: "+x.type()+", Final Amount: "+(x.amount() - (x.amount()*0.10)));
                case "OFFLINE" -> System.out.println("OrderID: "+x.id()+", OrderType: "+x.type()+", Final Amount: "+(x.amount() - (x.amount()*0.05)));
                default -> System.out.println("ERROR");
            }
        }
    }

}