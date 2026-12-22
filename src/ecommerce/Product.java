package ecommerce;

import java.math.BigDecimal;

public final class Product{
    private final Long id;
    private final String name;
    private final BigDecimal price;

    public Long getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public Product(Long id, String name, BigDecimal price){
        if(id <= 0 || name == null || name.isBlank() || price == null || price.signum() <= 0){
            throw new IllegalArgumentException("Parametros inválidos para criar o produto.");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }
}