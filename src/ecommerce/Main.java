package ecommerce;

import java.math.BigDecimal;

public class Main{
    public static void main(String[] args){

        Product mouse = new Product(1l, "Mouse", BigDecimal.valueOf(100));
        Product teclado = new Product(1l, "Teclado", BigDecimal.valueOf(250));


        Order order = new Order(1);
        order.addItem(new OrderItem(mouse, 2));
        order.addItem(new OrderItem(teclado, 1));
        System.out.println("Valor total do pedido: R$" + order.total());

    }
}