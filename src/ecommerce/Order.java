package ecommerce;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order{

    private final long id;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.PENDING;

    public Order(long id){
        if(id <= 0){
            throw new IllegalArgumentException("Invalid id");
        }
        this.id = id;
    }

    public BigDecimal total(){
        BigDecimal total = BigDecimal.ZERO;
        for(OrderItem item : items){
            total = total.add(item.subtotal());
        }
        return total;
    }

    public void enshurePending(){
        if(this.status != OrderStatus.PENDING){
            throw new IllegalStateException("Invalid status to change order");
        }
    }

    public void cancel(){
        enshurePending();
        this.status = OrderStatus.CANCELLED;
    }

    public void markAsPaid(){
        if(this.items.isEmpty()){
            throw new IllegalStateException("Empty order cannot by paid.");
        }
        enshurePending();
        this.status = OrderStatus.PAID;
    }

    public void removeItem(long id){
        enshurePending();
        if(id <= 0) {
            throw new IllegalArgumentException("Invalid id");
        }
        items.removeIf(item -> item.getId() == id);
    }

    public void addItem(OrderItem item){
        enshurePending();
        items.add(item);
    }

    public OrderStatus getStatus(){
        return this.status;
    }

    public List<OrderItem> getItems(){
        return this.items;
    }
}