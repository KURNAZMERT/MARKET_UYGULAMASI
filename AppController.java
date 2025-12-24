package controller;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import model.*;

public class AppController {
    private List<Category> categories = new ArrayList<>();
    private List<Product> products = new ArrayList<>();
    private Cart cart = new Cart();

    public AppController(){

        // ✅ Yeni Market Kategorileri
        Category cat1 = new Category(1, "Meyve & Sebze", "🥬");
        Category cat2 = new Category(2, "İçecekler", "🥤");
        Category cat3 = new Category(3, "Atıştırmalıklar", "🍫");
        Category cat4 = new Category(4, "Temel Gıda", "🍞");
        Category cat5 = new Category(5, "Temizlik Ürünleri", "🧽");

        categories.add(cat1);
        categories.add(cat2);
        categories.add(cat3);
        categories.add(cat4);
        categories.add(cat5);

        // -------------------------------
        // 🍏 MEYVE & SEBZE
        // -------------------------------
        products.add(new Product(1, "Elma (1 kg)", "Taze günlük elma", bd("35.90"), cat1, "images/elma.jpg", 10));
        products.add(new Product(2, "Muz (1 kg)", "İthal muz", bd("48.50"), cat1, "images/muz.jpg"));
        products.add(new Product(3, "Domates (1 kg)", "Doğal köy domatesi", bd("29.90"), cat1, "images/domates.jpg"));
        products.add(new Product(4, "Salatalık (1 kg)", "Seradan taze salatalık", bd("22.90"), cat1, "images/salatalik.jpg"));
        products.add(new Product(5, "Patates (2.5 kg)", "Günlük hasat", bd("39.90"), cat1, "images/patates.jpg", 5));
        products.add(new Product(6, "Soğan (2 kg)", "Kuru soğan", bd("24.90"), cat1, "images/sogan.jpg"));

        // -------------------------------
        // 🥤 İÇECEKLER
        // -------------------------------
        products.add(new Product(7, "Coca Cola 1L", "Klasik pet şişe", bd("22.50"), cat2, "images/cola.jpg"));
        products.add(new Product(8, "Fanta 1L", "Portakallı gazlı içecek", bd("21.50"), cat2, "images/fanta.jpg"));
        products.add(new Product(9, "Ayran 300 ml", "Geleneksel fermente", bd("9.90"), cat2, "images/ayran.jpg"));
        products.add(new Product(10, "Meyve Suyu 1L", "Karışık meyveli", bd("18.90"), cat2, "images/meyvesuyu.jpg", 10));
        products.add(new Product(11, "Enerji İçeceği", "Yüksek enerji", bd("34.90"), cat2, "images/enerji.jpg"));
        products.add(new Product(12, "Soda 6'lı", "Doğal maden suyu", bd("17.50"), cat2, "images/soda.jpg"));

        // -------------------------------
        // 🍫 ATIŞTIRMALIKLAR
        // -------------------------------
        products.add(new Product(13, "Eti Cicibebe", "1 yaş üstü için ideal", bd("28.90"), cat3, "images/cicibebe.jpg"));
        products.add(new Product(14, "Lays Klasik 107g", "Kıtır patates cipsi", bd("29.90"), cat3, "images/lays.jpg", 15));
        products.add(new Product(15, "Ülker Çikolata 60g", "Sütlü çikolata", bd("17.90"), cat3, "images/ulker.jpg"));
        products.add(new Product(16, "Brownie Kek", "Yoğun çikolatalı", bd("14.90"), cat3, "images/brownie.jpg"));
        products.add(new Product(17, "Ruffles 107g", "Dalga dalga patates", bd("32.90"), cat3, "images/ruffles.jpg"));
        products.add(new Product(18, "Bisküvi 4'lü", "Ekonomik paket", bd("12.90"), cat3, "images/biskuvi.jpg"));

        // -------------------------------
        // 🍞 TEMEL GIDA
        // -------------------------------
        products.add(new Product(19, "Un 5 Kg", "Çok amaçlı buğday unu", bd("110.90"), cat4, "images/un.jpg"));
        products.add(new Product(20, "Toz Şeker 2 Kg", "Kristal beyaz şeker", bd("74.90"), cat4, "images/seker.jpg"));
        products.add(new Product(21, "Süt 1L", "Günlük pastörize", bd("19.90"), cat4, "images/sut.jpg", 5));
        products.add(new Product(22, "Pirinç 2.5 Kg", "Osmancık pirinç", bd("89.90"), cat4, "images/pirinc.jpg"));
        products.add(new Product(23, "Makarna 500g", "Durum buğdayı", bd("12.90"), cat4, "images/makarna.jpg"));
        products.add(new Product(24, "Ayçiçek Yağı 1L", "Rafine yağ", bd("54.90"), cat4, "images/yag.jpg"));

        // -------------------------------
        // 🧽 TEMİZLİK ÜRÜNLERİ
        // -------------------------------
        products.add(new Product(25, "Bulaşık Deterjanı", "Limon aromalı", bd("39.90"), cat5, "images/bulasik.jpg"));
        products.add(new Product(26, "Çamaşır Deterjanı 2L", "Yoğun formül", bd("79.90"), cat5, "images/camasir.jpg"));
        products.add(new Product(27, "Yüzey Temizleyici", "Hijyenik temizlik", bd("34.90"), cat5, "images/yuzey.jpg", 10));
        products.add(new Product(28, "Kağıt Havlu 12'li", "Ultra emici", bd("89.90"), cat5, "images/havlu.jpg"));
        products.add(new Product(29, "Tuvalet Kağıdı 16'lı", "Extra yumuşak", bd("119.90"), cat5, "images/tuvalet.jpg"));
        products.add(new Product(30, "Çöp Torbası 20'li", "Orta boy", bd("22.50"), cat5, "images/cop.jpg"));
    }

    private BigDecimal bd(String v){
        return new BigDecimal(v);
    }

    public List<Category> getCategories(){ return categories; }
    public List<Product> getAllProducts(){ return products; }

    public List<Product> searchProducts(String keyword){
        if(keyword == null || keyword.trim().isEmpty()) return new ArrayList<>(products);
        String k = keyword.toLowerCase();
        return products.stream().filter(p ->
                p.getName().toLowerCase().contains(k) ||
                p.getDescription().toLowerCase().contains(k) ||
                p.getCategory().getName().toLowerCase().contains(k)
        ).collect(Collectors.toList());
    }

    public List<Product> getProductsByCategoryName(String name){
        if(name == null) return new ArrayList<>(products);
        return products.stream().filter(p ->
                p.getCategory() != null && p.getCategory().getName().equals(name)
        ).collect(Collectors.toList());
    }

    public Cart getCart(){ return cart; }
}
