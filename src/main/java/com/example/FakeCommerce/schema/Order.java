package com.example.FakeCommerce.schema;

import jakarta.persistence.Entity;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="orders")
public class Order extends BaseEntity {

   private OrderStatus status;

    @ManyToMany
    @JoinTable(name="order_products",
    joinColumns = @JoinColumn(name="order_id"), //the FK belonging to the same schema - order
    inverseJoinColumns = @JoinColumn(name="product_id")) //the FK belonging to the other schema - product
    private List<Product> products;
    
}
