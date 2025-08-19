package com.example.ecommerce.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

public class CartItem {

    @Entity

    public static class OrderItem {


        @Id

        @GeneratedValue

        private Long
                id;

        @ManyToOne

        private Order
                order;

        @ManyToOne

        private Product.product
                product;

        private int quantity;

        private String name;

        private double price;

        private String
                imageName;

        public void setProduct(Product.product dbProduct) {
        }

        public void setQuantity(int i) {
        }

        public void setOrder(Order order) {
        }

        public void setPrice(double price) {

        }
    }
}


