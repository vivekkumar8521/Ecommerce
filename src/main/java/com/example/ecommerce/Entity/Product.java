package com.example.ecommerce.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

public class Product {

    public void setImageName(String fileName) {
    }

    public double getPrice() {


        return 0;
    }

    public Long getId() {
        return null;
    }

    public String getName() {


        return "";
    }

    @Entity

    public class product {

        @Id

        @GeneratedValue

        private Long
                id;

        private String
                name;

        private String
                description;

        private double price;

        private String
                imageName;

        private int stock;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getImageName() {
            return imageName;
        }

        public void setImageName(String imageName) {
            this.imageName = imageName;
        }

        public int getStock() {
            return stock;
        }

        public void setStock(int stock) {
            this.stock = stock;
        }

        @Override
        public String toString() {
            return "Product{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", description='" + description + '\'' +
                    ", price=" + price +
                    ", imageName='" + imageName + '\'' +
                    ", stock=" + stock +
                    '}';
        }
    }
}
