package ecommerce;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order{

    private final List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item){
        items.add(item);
    }

    public BigDecimal total(){
        BigDecimal total = BigDecimal.ZERO;
        for(OrderItem item : items){
            total = total.add(item.subtotal());
        }
        return total;
    }
}