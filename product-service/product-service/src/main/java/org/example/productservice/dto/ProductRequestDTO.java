package org.example.productservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class ProductRequestDTO {

    @NotBlank(message = "name must not be blank")
    private String name;

    @Min(value = 1, message = "price must be greater than 0")
    private BigDecimal price;

    @Min(value = 0, message = "stockQuantity must be greater than or equal to 0")
    private Integer stockQuantity;

    public ProductRequestDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
}