package ecommerce;

import java.math.BigDecimal;
import java.util.List;

public class Main{
    public static void main(String[] args){

        Product mouse = new Product(1l, "Mouse", BigDecimal.valueOf(100));
        Product teclado = new Product(1l, "Teclado", BigDecimal.valueOf(250));


        Order order = new Order(1);
        order.addItem(new OrderItem(1l, mouse, 2));
        order.addItem(new OrderItem(2l, teclado, 1));
        System.out.println("Valor total do pedido: R$" + order.total());
        System.out.println(order.getStatus());
        List<OrderItem> items = order.getItems();
        for (OrderItem item : items){
            System.out.println(item.getProduct().getName());
        }
        order.removeItem(2);
        for (OrderItem item : items){
            System.out.println(item.getProduct().getName());
        }

    }
}