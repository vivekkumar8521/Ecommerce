package com.example.ecommerce.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Order {

    public void setUserEmail(String name) {
    }

    public void setOrderDate(LocalDateTime now) {

    }

    public void setTotalAmount(double total) {
    }

    public Calendar getItems() {


        return null;
    }

    public String getId() {


        return "";
    }

    @Entity

    @Table(name
            = "orders")

    public class order {


        @Id
        @GeneratedValue

        private Long
                id;

        private String
                userEmail;

        private LocalDateTime orderDate;

        private double totalAmount;

        @OneToMany(mappedBy
                = "order", cascade = CascadeType.ALL)

        private List<CartItem.OrderItem> items = new ArrayList<>();
    }
    }
