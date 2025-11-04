package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatLightLaf;

import controller.HomeController;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.net.URL;

public class home extends JFrame {


    private static final Color CLR_SIDEBAR    = new Color(0x0083A0);
    private static final Color CLR_BTN_BG     = new Color(0x1798B5);
    private static final Color CLR_BTN_HOV    = new Color(0x71D6E3);
    private static final Color CLR_TEXT_LIGHT = Color.WHITE;
    private static final Color CLR_TOPBAR_TXT = new Color(0x02,0x3E,0x8A);
  
    // Nút ở Sidebar
    public JButton btnManageRoom;
    public JButton btnBooking;
    public JButton btnCustomer;
    public JButton btnService;
    public JButton btnInvoice;
    public JButton btnManageEmployee;
    public JButton btnReport;

    // Thanh trên
    public JLabel lblUserName;
    public JLabel logout;

    public JPanel contentArea;
    private CardLayout cardLayout;

    public home() {
        setTitle("Hana Hotel — Trang chủ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== SIDEBAR =====
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(260, getHeight()));
        sidebar.setBackground(CLR_SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(16, 16, 16, 16));

        JLabel logo = new JLabel(loadIcon("/img/laugau.png", 270, 140));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(12));

        JPanel btnCol = new JPanel(new GridLayout(0, 1, 0, 12));
        btnCol.setOpaque(false);

        btnManageRoom       = createSidebarButton("Quản lý phòng",      "/img/room.png");
        btnBooking          = createSidebarButton("Quản lý đặt phòng",  "/img/booking.png");
        btnCustomer         = createSidebarButton("Quản lý khách hàng", "/img/customer.png");
        btnService          = createSidebarButton("Quản lý dịch vụ",    "/img/service.png");
        btnInvoice          = createSidebarButton("Quản lý hóa đơn",    "/img/invoice.png");
        btnManageEmployee   = createSidebarButton("Quản lý nhân viên",  "/img/employees.png");
        btnReport           = createSidebarButton("Thống kê doanh thu", "/img/income.png");

        btnCol.add(btnManageRoom);
        btnCol.add(btnBooking);
        btnCol.add(btnCustomer);
        btnCol.add(btnService);
        btnCol.add(btnInvoice);
        btnCol.add(btnManageEmployee);
        btnCol.add(btnReport);

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(btnCol);
        sidebar.add(Box.createVerticalGlue());
        add(sidebar, BorderLayout.WEST);

        // ===== MAIN AREA =====
        JPanel mainArea = new JPanel(new BorderLayout());

        JPanel topBar = buildTopBar();
        mainArea.add(topBar, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(Color.WHITE);

        contentArea.add(makePlaceholder("Màn hình Quản lý phòng"), "room");
        contentArea.add(makePlaceholder("Màn hình Quản lý đặt phòng"), "booking");
        contentArea.add(makePlaceholder("Màn hình Quản lý khách hàng"), "customer");
        contentArea.add(makePlaceholder("Màn hình Quản lý dịch vụ"), "service");
        contentArea.add(makePlaceholder("Màn hình Quản lý hóa đơn"), "invoice");
        contentArea.add(makePlaceholder("Màn hình Quản lý nhân viên"), "employee");
        contentArea.add(makePlaceholder("Màn hình Thống kê doanh thu"), "report");

        mainArea.add(contentArea, BorderLayout.CENTER);
        add(mainArea, BorderLayout.CENTER);

        showView("room");
    }

    private JPanel buildTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(new EmptyBorder(14, 18, 14, 18));

        JLabel lblWelcome = new JLabel("Xin chào!");
        lblWelcome.setFont(topBar.getFont().deriveFont(Font.BOLD, 18f));
        lblWelcome.setForeground(CLR_TOPBAR_TXT);
        topBar.add(lblWelcome, BorderLayout.WEST);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(0, 18, 0, 18));
        topBar.add(center, BorderLayout.CENTER);

        JPanel rightIcons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightIcons.setOpaque(false);
        JLabel userIcon = new JLabel(loadIcon("/img/icons8-user-100.png", 30, 30));
        lblUserName = new JLabel("Iris Wang");
        lblUserName.setForeground(CLR_TOPBAR_TXT);
        lblUserName.setBorder(new EmptyBorder(0, 6, 0, 0));
        logout = new JLabel(loadIcon("/img/icons8-logout-90.png", 30, 30));
        logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rightIcons.add(userIcon);
        rightIcons.add(lblUserName);
        rightIcons.add(new JLabel("  "));
        rightIcons.add(logout);
        topBar.add(rightIcons, BorderLayout.EAST);

        return topBar;
    }

    private JButton createSidebarButton(String text, String iconPath) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setForeground(CLR_TEXT_LIGHT);
        btn.setBackground(CLR_BTN_BG);

        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIcon(loadIcon(iconPath, 18, 18));
        btn.setIconTextGap(10);
        btn.setPreferredSize(new Dimension(210, 40));
        btn.setMaximumSize(new Dimension(210, 40));

        btn.setOpaque(true);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(CLR_BTN_HOV); }
            @Override public void mouseExited (java.awt.event.MouseEvent e) { btn.setBackground(CLR_BTN_BG); }
        });
        return btn;
    }

    static class RoundedLineBorder implements javax.swing.border.Border {
        private final Color color;
        private final int arc;
        RoundedLineBorder(Color c, int arc) { this.color = c; this.arc = arc; }
        @Override public Insets getBorderInsets(Component c) { return new Insets(6, 10, 6, 10); }
        @Override public boolean isBorderOpaque() { return false; }
        @Override public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.draw(new RoundRectangle2D.Float(x+0.5f, y+0.5f, w-1f, h-1f, arc, arc));
            g2.dispose();
        }
    }

    private JPanel makePlaceholder(String text) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        JLabel l = new JLabel(text);
        l.setFont(l.getFont().deriveFont(Font.PLAIN, 18f));
        p.add(l);
        return p;
    }

    public void showView(String key) {
        cardLayout.show(contentArea, key);
    }

    private ImageIcon loadIcon(String resourcePath, int w, int h) {
        try {
            URL url = getClass().getResource(resourcePath);
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) { }
        BufferedImage bi = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = bi.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(200, 205, 210));
        g2.fill(new RoundRectangle2D.Float(0, 0, w, h, 6, 6));
        g2.dispose();
        return new ImageIcon(bi);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // ===== Bật FlatLaf để UI premium =====
            FlatLightLaf.setup();
            UIManager.put("Component.arc", 16);
            UIManager.put("Button.arc", 18);
            
            UIManager.put("TextComponent.arc", 14);
            UIManager.put("ScrollBar.showButtons", true);
            UIManager.put("Component.focusWidth", 1);
            UIManager.put("Component.innerFocusWidth", 0);

            home homeView = new home(); // tạo giao diện chính
            new HomeController(homeView);
            homeView.setVisible(true);
        });
    }
}
