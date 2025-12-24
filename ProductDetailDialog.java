package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import model.Product;

public class ProductDetailDialog extends JDialog {
    private static final long serialVersionUID = 1L;
    private final Color ACCENT_COLOR = new Color(63, 81, 181);
    private final Color SUCCESS_COLOR = new Color(46, 139, 87);

    public ProductDetailDialog(JFrame parent, Product p, ActionListener addToCartAction, boolean isDarkMode) {
        super(parent, "Ürün Detayı", true);
        setSize(550, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        // Tema Renkleri
        Color bg = isDarkMode ? new Color(35, 35, 35) : Color.WHITE;
        Color fg = isDarkMode ? Color.WHITE : new Color(40, 40, 40);
        getContentPane().setBackground(bg);

        // --- ÜST PANEL: RESİM ---
        JPanel imgContainer = new JPanel(new BorderLayout());
        imgContainer.setBackground(isDarkMode ? new Color(45, 45, 45) : new Color(245, 247, 250));
        imgContainer.setPreferredSize(new Dimension(550, 300));

        JLabel imgLabel;
        try {
            if (p.getImagePath() != null && !p.getImagePath().isEmpty()) {
                ImageIcon icon = new ImageIcon(p.getImagePath());
                // Resmi orantılı ölçeklendir
                Image scaled = icon.getImage().getScaledInstance(400, 250, Image.SCALE_SMOOTH);
                imgLabel = new JLabel(new ImageIcon(scaled));
            } else { throw new Exception(); }
        } catch(Exception e) {
            imgLabel = new JLabel("📦", SwingConstants.CENTER);
            imgLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
            imgLabel.setForeground(Color.GRAY);
        }
        imgContainer.add(imgLabel, BorderLayout.CENTER);
        add(imgContainer, BorderLayout.NORTH);

        // --- ORTA PANEL: BİLGİLER ---
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(bg);
        contentPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        // Kategori Rozeti
        JLabel categoryTag = new JLabel(p.getCategory() != null ? p.getCategory().getName().toUpperCase() : "GENEL");
        categoryTag.setFont(new Font("Segoe UI", Font.BOLD, 10));
        categoryTag.setForeground(ACCENT_COLOR);
        contentPanel.add(categoryTag);
        contentPanel.add(Box.createVerticalStrut(5));

        // Ürün Adı
        JLabel nameLabel = new JLabel(p.getName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        nameLabel.setForeground(fg);
        contentPanel.add(nameLabel);
        contentPanel.add(Box.createVerticalStrut(15));

        // Açıklama
        JTextArea descArea = new JTextArea(p.getDescription() != null ? p.getDescription() : "Bu ürün için bir açıklama bulunmamaktadır.");
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setEditable(false);
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descArea.setForeground(isDarkMode ? Color.LIGHT_GRAY : Color.DARK_GRAY);
        descArea.setBackground(bg);
        
        JScrollPane scroll = new JScrollPane(descArea);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        contentPanel.add(scroll);

        add(contentPanel, BorderLayout.CENTER);

        // --- ALT PANEL: FİYAT VE BUTONLAR ---
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(bg);
        bottomPanel.setBorder(new EmptyBorder(15, 25, 20, 25));

        // Fiyat Bilgisi
        JPanel pricePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pricePanel.setOpaque(false);

        if(p.hasDiscount()) {
            JLabel oldPrice = new JLabel("<html><strike>" + p.getPrice() + "₺</strike></html>");
            oldPrice.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            oldPrice.setForeground(Color.GRAY);
            
            JLabel newPrice = new JLabel(p.getDiscountedPrice() + " ₺");
            newPrice.setFont(new Font("Segoe UI", Font.BOLD, 22));
            newPrice.setForeground(SUCCESS_COLOR);
            
            pricePanel.add(oldPrice);
            pricePanel.add(Box.createHorizontalStrut(10));
            pricePanel.add(newPrice);
        } else {
            JLabel price = new JLabel(p.getPrice() + " ₺");
            price.setFont(new Font("Segoe UI", Font.BOLD, 22));
            price.setForeground(SUCCESS_COLOR);
            pricePanel.add(price);
        }
        bottomPanel.add(pricePanel, BorderLayout.WEST);

        // Butonlar
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);

        JButton addBtn = new JButton("Sepete Ekle");
        addBtn.setPreferredSize(new Dimension(140, 40));
        addBtn.setBackground(ACCENT_COLOR);
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        addBtn.setFocusPainted(false);
        addBtn.addActionListener(addToCartAction);

        JButton closeBtn = new JButton("Kapat");
        closeBtn.setPreferredSize(new Dimension(90, 40));
        closeBtn.addActionListener(e -> dispose());

        buttonPanel.add(addBtn);
        buttonPanel.add(closeBtn);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }
}