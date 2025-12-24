package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import model.Product;

public class ProductCard extends JPanel {
    private static final long serialVersionUID = 1L;

    // Modern Renk Paleti
    private final Color ACCENT_COLOR = new Color(63, 81, 181); // Indigo Mavi
    private final Color SUCCESS_COLOR = new Color(46, 139, 87); // Deniz Yeşili
    private final Color DISCOUNT_RED = new Color(235, 64, 52); // Soft Kırmızı
    private final Color LIGHT_BG = Color.WHITE;
    private final Color DARK_BG = new Color(40, 42, 45);
    private final Color BORDER_COLOR = new Color(230, 230, 230);

    private JPanel infoPanel, actionPanel;
    private JLabel nameLabel, priceLabel, oldPriceLabel, imgLabel;
    private JButton favBtn, addBtn;
    private boolean isDark = false;

    public ProductCard(Product p, ActionListener onAdd, ActionListener onFav) {
        setPreferredSize(new Dimension(210, 310)); 
        setLayout(new BorderLayout(0, 5));
        setOpaque(true);
        setBackground(LIGHT_BG);

        // --- GÖRSEL ALANI (Üst) ---
        imgLabel = new JLabel("📦", SwingConstants.CENTER);
        imgLabel.setPreferredSize(new Dimension(210, 160));
        imgLabel.setOpaque(false);
        
        try {
            if (p.getImagePath() != null) {
                ImageIcon icon = new ImageIcon(p.getImagePath());
                Image scaled = icon.getImage().getScaledInstance(180, 140, Image.SCALE_SMOOTH);
                imgLabel.setIcon(new ImageIcon(scaled));
                imgLabel.setText("");
            }
        } catch(Exception e) {
            imgLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 45));
        }

        // İndirim Rozeti (Görselin üzerine bindirilmiş)
        if(p.hasDiscount()){
            imgLabel.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 5));
            JLabel badge = new JLabel("-" + p.getDiscountPercent() + "%");
            badge.setOpaque(true);
            badge.setBackground(DISCOUNT_RED);
            badge.setForeground(Color.WHITE);
            badge.setFont(new Font("Segoe UI", Font.BOLD, 10));
            badge.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
            imgLabel.add(badge);
        }
        add(imgLabel, BorderLayout.NORTH);

        // --- BİLGİ ALANI (Orta) ---
        infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));

        nameLabel = new JLabel(p.getName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Fiyat Satırı
        JPanel priceContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        priceContainer.setOpaque(false);

        if(p.hasDiscount()){
            oldPriceLabel = new JLabel(p.getPrice() + "₺");
            oldPriceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            oldPriceLabel.setForeground(Color.GRAY);
            oldPriceLabel.setText("<html><strike>" + p.getPrice() + "₺</strike></html>");
            priceContainer.add(oldPriceLabel);
            
            priceLabel = new JLabel(p.getDiscountedPrice() + "₺");
        } else {
            priceLabel = new JLabel(p.getPrice() + "₺");
        }
        
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        priceLabel.setForeground(SUCCESS_COLOR);
        priceContainer.add(priceLabel);

        infoPanel.add(nameLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(priceContainer);
        add(infoPanel, BorderLayout.CENTER);

        // --- BUTONLAR (Alt) ---
        actionPanel = new JPanel(new BorderLayout(8, 0));
        actionPanel.setOpaque(false);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        favBtn = new JButton(p.isFavorite() ? "❤️" : "🤍");
        styleIconButton(favBtn);
        favBtn.addActionListener(onFav);

        addBtn = new JButton("Sepete Ekle");
        stylePrimaryButton(addBtn);
        addBtn.addActionListener(onAdd);

        actionPanel.add(favBtn, BorderLayout.WEST);
        actionPanel.add(addBtn, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);

        // Hover Efekti
        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { setHover(true); }
            public void mouseExited(MouseEvent e) { setHover(false); }
        });

        updateUIStyle();
    }

    private void styleIconButton(JButton btn) {
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        btn.setPreferredSize(new Dimension(40, 35));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setBackground(ACCENT_COLOR);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void setHover(boolean hover) {
        if (hover) {
            setBackground(isDark ? new Color(50, 52, 55) : new Color(250, 252, 255));
            setBorder(BorderFactory.createLineBorder(ACCENT_COLOR, 1, true));
        } else {
            updateUIStyle();
        }
    }

    public void setDarkMode(boolean darkMode) {
        this.isDark = darkMode;
        updateUIStyle();
    }

    private void updateUIStyle() {
        Color bg = isDark ? DARK_BG : LIGHT_BG;
        Color fg = isDark ? Color.WHITE : Color.BLACK;

        setBackground(bg);
        infoPanel.setBackground(bg);
        actionPanel.setBackground(bg);
        nameLabel.setForeground(fg);
        
        if (oldPriceLabel != null) oldPriceLabel.setForeground(Color.GRAY);
        priceLabel.setForeground(isDark ? new Color(120, 220, 150) : SUCCESS_COLOR);

        favBtn.setBorder(BorderFactory.createLineBorder(isDark ? new Color(80, 80, 80) : new Color(220, 220, 220)));
        favBtn.setForeground(isDark ? Color.WHITE : Color.BLACK);

        setBorder(BorderFactory.createLineBorder(isDark ? new Color(60, 60, 60) : BORDER_COLOR, 1, true));
        repaint();
    }
}