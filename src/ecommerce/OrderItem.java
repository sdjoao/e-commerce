package ecommerce;

import java.math.BigDecimal;
import java.util.Objects;

public final class OrderItem {

    private final Product product;
    private final int quantity;

    public Product getProduct(){
        return this.product;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public OrderItem(Product product, int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantidade inválida, deve ser positiva para criar a ordem.");
        }
        this.product = Objects.requireNonNull(product, "Produto obrigatório para criar a ordem.");
        this.quantity = quantity;
    }

    public BigDecimal subtotal(){
        return product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
}
