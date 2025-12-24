package model;

import java.math.BigDecimal;

public class Product {
    private int id;
    private String name;
    private String description;
    private BigDecimal price;
    private Category category;
    private String imagePath;
    private boolean favorite;
    private int discountPercent; // 0 = yok

    public Product(int id, String name, String description, BigDecimal price, Category category, String imagePath) {
        this(id, name, description, price, category, imagePath, 0);
    }

    public Product(int id, String name, String description, BigDecimal price, Category category, String imagePath, int discountPercent) {
        this.id = id; this.name = name; this.description = description; this.price = price;
        this.category = category; this.imagePath = imagePath;
        this.favorite = false; this.discountPercent = discountPercent;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getDescription(){ return description; }
    public java.math.BigDecimal getPrice(){ return price; }
    public Category getCategory(){ return category; }
    public String getImagePath(){ return imagePath; }
    public boolean isFavorite(){ return favorite; }
    public void setFavorite(boolean fav){ favorite = fav; }
    public int getDiscountPercent(){ return discountPercent; }
    public boolean hasDiscount(){ return discountPercent>0; }
    public java.math.BigDecimal getDiscountedPrice(){
        if (!hasDiscount()) return price;
        java.math.BigDecimal perc = new java.math.BigDecimal(100 - discountPercent).divide(new java.math.BigDecimal(100));
        return price.multiply(perc).setScale(2, java.math.RoundingMode.HALF_UP);
    }
}
