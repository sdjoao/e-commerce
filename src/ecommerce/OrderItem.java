package ecommerce;

import java.math.BigDecimal;
import java.util.Objects;

public final class OrderItem {

    private final long id;
    private final Product product;
    private final int quantity;

    public long getId(){
        return this.id;
    }

    public Product getProduct() {
        return this.product;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public OrderItem(long id, Product product, int quantity){
        if(id <= 0){
            throw new IllegalArgumentException("Invalid id");
        }
        if(quantity <= 0){
            throw new IllegalArgumentException("Invalid quantity,  almost be positive");
        }
        this.id = id;
        this.product = Objects.requireNonNull(product, "Cannot find product, invalid state");
        this.quantity = quantity;
    }

    public BigDecimal subtotal(){
        return product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
}
