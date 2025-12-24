package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems(){ return items; }

    public void addItem(Product p, int qty) {
        for (CartItem it : items) {
            if (it.getProduct().getId() == p.getId()) {
                it.setQuantity(it.getQuantity() + qty);
                if (it.getQuantity() <= 0) items.remove(it);
                return;
            }
        }
        if (qty > 0) items.add(new CartItem(p, qty));
    }

    public void removeItem(Product p) { items.removeIf(i -> i.getProduct().getId() == p.getId()); }
    public void clearCart(){ items.clear(); }

    public BigDecimal getTotalPrice(){
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem i : items) total = total.add(i.getTotalPrice());
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public int totalQuantity(){
        int s=0; for(CartItem i: items) s+=i.getQuantity(); return s;
    }
}
