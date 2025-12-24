package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import controller.AppController;
import model.*;

public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private AppController controller = new AppController();
    private JPanel productPanel;
    private JLabel totalLabel;
    private JComboBox<String> categoryBox;
    private JTextField searchField;
    private JLabel miniCartLabel;
    private boolean darkMode = false;

    private final Color PRIMARY_COLOR = new Color(0, 123, 255); 

    public MainFrame() {
        setTitle("MarketPro v2.0 - Profesyonel Yönetim");
        setSize(1280, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. ÜST HEADER PANEL
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 80));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        JLabel logo = new JLabel("  🛍️ MarketPro");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(PRIMARY_COLOR);
        header.add(logo, BorderLayout.WEST);

        JPanel searchContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        searchContainer.setOpaque(false);
        searchField = new JTextField(35);
        searchField.setPreferredSize(new Dimension(0, 35));
        
        JButton searchBtn = new JButton("Ara");
        stylePrimaryButton(searchBtn);
        searchBtn.addActionListener(e -> refreshProducts());
        
        searchContainer.add(searchField);
        searchContainer.add(searchBtn);
        header.add(searchContainer, BorderLayout.CENTER);

        JPanel topActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20));
        topActions.setOpaque(false);

        JButton darkToggle = new JButton("🌙");
        darkToggle.setFocusPainted(false);
        darkToggle.addActionListener(e -> toggleDarkMode());

        miniCartLabel = new JLabel("🛒 Sepet (0)");
        miniCartLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        miniCartLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        miniCartLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) { showCart(); }
        });

        topActions.add(darkToggle);
        topActions.add(miniCartLabel);
        header.add(topActions, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // 2. SOL SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(new Color(250, 250, 250));
        sidebar.setBorder(new EmptyBorder(20, 10, 20, 10));

        JLabel catTitle = new JLabel("KATEGORİLER");
        catTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        catTitle.setForeground(Color.GRAY);
        sidebar.add(catTitle);
        sidebar.add(Box.createVerticalStrut(10));

        categoryBox = new JComboBox<>();
        categoryBox.addItem("Tümü");
        for (Category c : controller.getCategories()) categoryBox.addItem(c.getName());
        categoryBox.setMaximumSize(new Dimension(200, 35));
        categoryBox.addActionListener(e -> refreshProducts());
        sidebar.add(categoryBox);

        sidebar.add(Box.createVerticalStrut(30));
        JButton favView = new JButton("❤️ Favorilerim");
        favView.addActionListener(e -> showFavorites());
        sidebar.add(favView);

        add(sidebar, BorderLayout.WEST);

        // 3. MERKEZ ÜRÜN ALANI
        productPanel = new JPanel(new WrapLayout(FlowLayout.LEFT, 20, 20));
        productPanel.setBackground(new Color(248, 249, 252));
        JScrollPane scroll = new JScrollPane(productPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        // 4. ALT DURUM ÇUBUĞU
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(Color.WHITE);
        statusBar.setPreferredSize(new Dimension(0, 50));
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));

        totalLabel = new JLabel("  Toplam Tutar: 0.00₺");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        totalLabel.setForeground(PRIMARY_COLOR);

        JButton checkoutBtn = new JButton("Alışverişi Tamamla");
        stylePrimaryButton(checkoutBtn);
        checkoutBtn.addActionListener(e -> showCart());

        JPanel statusRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 8));
        statusRight.setOpaque(false);
        statusRight.add(checkoutBtn);

        statusBar.add(totalLabel, BorderLayout.WEST);
        statusBar.add(statusRight, BorderLayout.EAST);
        add(statusBar, BorderLayout.SOUTH);

        refreshProducts();
        setVisible(true);
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setBackground(PRIMARY_COLOR);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
    }

    private void toggleDarkMode() {
        darkMode = !darkMode;
        Color bg = darkMode ? new Color(25, 25, 25) : new Color(248, 249, 252);
        productPanel.setBackground(bg);
        getContentPane().setBackground(bg);
        refreshProducts();
    }

    private void refreshProducts() {
        String kw = searchField.getText();
        String cat = (String) categoryBox.getSelectedItem();
        List<Product> list;
        if (cat == null || cat.equals("Tümü")) {
            list = controller.searchProducts(kw);
        } else {
            list = controller.getProductsByCategoryName(cat);
        }
        showProducts(list);
    }

    private void showProducts(List<Product> products) {
        productPanel.removeAll();
        for (Product p : products) {
            ProductCard card = new ProductCard(p,
                e -> { controller.getCart().addItem(p, 1); updateCartSummary(); },
                e -> { p.setFavorite(!p.isFavorite()); refreshProducts(); }
            );
            card.setDarkMode(this.darkMode);
            productPanel.add(card);
        }
        productPanel.revalidate();
        productPanel.repaint();
    }

    private void updateCartSummary() {
        totalLabel.setText("  Toplam Tutar: " + controller.getCart().getTotalPrice() + "₺");
        miniCartLabel.setText("🛒 Sepet (" + controller.getCart().totalQuantity() + ")");
    }

    private void showCart() {
        CartDialog cd = new CartDialog(this, controller.getCart(), darkMode);
        cd.setVisible(true);
        updateCartSummary();
    }

    private void showFavorites() {
        List<Product> favs = controller.getAllProducts().stream().filter(Product::isFavorite).toList();
        if (favs.isEmpty()) { JOptionPane.showMessageDialog(this, "Favori yok."); return; }
        JDialog dlg = new JDialog(this, "Favorilerim", true);
        JPanel p = new JPanel(new WrapLayout(FlowLayout.LEFT, 15, 15));
        p.setBackground(darkMode ? new Color(25, 25, 25) : new Color(248, 249, 252));
        for (Product pr : favs) {
            ProductCard card = new ProductCard(pr, e -> { controller.getCart().addItem(pr, 1); updateCartSummary(); }, e2 -> { pr.setFavorite(!pr.isFavorite()); dlg.dispose(); showFavorites(); });
            card.setDarkMode(darkMode);
            p.add(card);
        }
        dlg.add(new JScrollPane(p));
        dlg.setSize(1000, 600);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(MainFrame::new);
    }
}