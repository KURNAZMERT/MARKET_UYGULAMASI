package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import model.Cart;
import model.CartItem;

public class CartDialog extends JDialog {

    private static final long serialVersionUID = 1L;
    private Cart cart;
    private JPanel listPanel;
    private JLabel totalLabel;
    private boolean darkMode;
    private final Color ACCENT_COLOR = new Color(63, 81, 181);

    public CartDialog(JFrame parent, Cart cart, boolean darkMode) {
        super(parent, "Sepetim", true);
        this.cart = cart;
        this.darkMode = darkMode;

        setSize(550, 650);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        Color bg = darkMode ? new Color(30, 30, 30) : Color.WHITE;
        Color fg = darkMode ? Color.WHITE : new Color(33, 37, 41);
        getContentPane().setBackground(bg);

        // --- ÜST PANEL (Header) ---
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(20, 25, 10, 25));

        JLabel title = new JLabel("🛒 Sepetiniz (" + cart.totalQuantity() + " Ürün)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(fg);
        header.add(title, BorderLayout.WEST);

        // Sepeti Temizle Butonu
        if (!cart.getItems().isEmpty()) {
            JButton clearBtn = new JButton("Sepeti Temizle");
            clearBtn.setForeground(Color.RED);
            clearBtn.setContentAreaFilled(false);
            clearBtn.setBorder(null);
            clearBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            clearBtn.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(this, "Tüm sepeti boşaltmak istiyor musunuz?", "Onay", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    cart.getItems().clear();
                    refreshCartUI();
                }
            });
            header.add(clearBtn, BorderLayout.EAST);
        }
        add(header, BorderLayout.NORTH);

        // --- LİSTE PANELİ ---
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(bg);
        listPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        // --- ALT PANEL (Özet ve Checkout) ---
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(darkMode ? new Color(40, 40, 40) : new Color(248, 249, 250));
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));
        footer.setPreferredSize(new Dimension(0, 100));

        totalLabel = new JLabel("Toplam: 0₺");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        totalLabel.setForeground(ACCENT_COLOR);
        totalLabel.setBorder(new EmptyBorder(0, 25, 0, 0));

        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 25));
        actionButtons.setOpaque(false);

        JButton checkoutBtn = new JButton("Ödemeye Geç →");
        checkoutBtn.setBackground(ACCENT_COLOR);
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setPreferredSize(new Dimension(160, 40));
        checkoutBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Ödeme ekranına yönlendiriliyorsunuz...");
        });

        actionButtons.add(checkoutBtn);
        footer.add(totalLabel, BorderLayout.WEST);
        footer.add(actionButtons, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);

        refreshCartUI();
    }

    private void refreshCartUI() {
        listPanel.removeAll();
        
        if (cart.getItems().isEmpty()) {
            showEmptyState();
        } else {
            for (CartItem item : cart.getItems()) {
                listPanel.add(createItemCard(item));
                listPanel.add(Box.createVerticalStrut(12));
            }
        }

        BigDecimal total = cart.getTotalPrice().setScale(2, RoundingMode.HALF_UP);
        totalLabel.setText("Toplam: " + total + "₺");

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createItemCard(CartItem item) {
        JPanel card = new JPanel(new BorderLayout(15, 0));
        Color cardBg = darkMode ? new Color(45, 45, 45) : Color.WHITE;
        card.setBackground(cardBg);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            new EmptyBorder(10, 15, 10, 15)
        ));
        card.setMaximumSize(new Dimension(500, 90));

        // Ürün Görseli (Küçük Thumbnail)
        JLabel imgLabel = new JLabel("📦", SwingConstants.CENTER);
        imgLabel.setPreferredSize(new Dimension(60, 60));
        imgLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 25));
        // Not: Eğer ürün görseli varsa buraya setIcon ile ekleyebilirsin

        // Bilgiler
        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setOpaque(false);
        JLabel name = new JLabel(item.getProduct().getName());
        name.setFont(new Font("Segoe UI", Font.BOLD, 15));
        name.setForeground(darkMode ? Color.WHITE : Color.BLACK);
        
        JLabel priceInfo = new JLabel(item.getProduct().getPrice() + "₺ x " + item.getQuantity());
        priceInfo.setForeground(Color.GRAY);
        
        info.add(name);
        info.add(priceInfo);

        // Adet Kontrolü
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 15));
        controls.setOpaque(false);

        JButton mBtn = createQtyBtn("-");
        JLabel qLbl = new JLabel(String.valueOf(item.getQuantity()));
        qLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        qLbl.setForeground(darkMode ? Color.WHITE : Color.BLACK);
        JButton pBtn = createQtyBtn("+");
        
        JButton delBtn = new JButton("🗑");
        delBtn.setForeground(Color.RED);
        delBtn.setContentAreaFilled(false);
        delBtn.setBorder(null);

        mBtn.addActionListener(e -> { cart.addItem(item.getProduct(), -1); refreshCartUI(); });
        pBtn.addActionListener(e -> { cart.addItem(item.getProduct(), 1); refreshCartUI(); });
        delBtn.addActionListener(e -> { cart.removeItem(item.getProduct()); refreshCartUI(); });

        controls.add(mBtn);
        controls.add(qLbl);
        controls.add(pBtn);
        controls.add(Box.createHorizontalStrut(10));
        controls.add(delBtn);

        card.add(imgLabel, BorderLayout.WEST);
        card.add(info, BorderLayout.CENTER);
        card.add(controls, BorderLayout.EAST);
        
        return card;
    }

    private JButton createQtyBtn(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(28, 28));
        btn.setMargin(new Insets(0,0,0,0));
        btn.setFocusPainted(false);
        return btn;
    }

    private void showEmptyState() {
        JLabel emptyMsg = new JLabel("Sepetinizde ürün bulunmamaktadır.", SwingConstants.CENTER);
        emptyMsg.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        emptyMsg.setForeground(Color.GRAY);
        emptyMsg.setBorder(new EmptyBorder(100, 0, 0, 0));
        emptyMsg.setAlignmentX(Component.CENTER_ALIGNMENT);
        listPanel.add(emptyMsg);
    }
}