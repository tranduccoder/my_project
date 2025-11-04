package ui;

import com.formdev.flatlaf.intellijthemes.FlatCyanLightIJTheme;

import model.JDBCUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;

public class login extends JFrame {

    // ======= Tông màu xanh pastel đồng bộ Home =======
    private static final Color CLR_SIDEBAR    = new Color(0x00,0x77,0xB6);
    private static final Color CLR_BTN_BG     = new Color(0x00,0x96,0xC7);
    private static final Color CLR_BTN_HOV    = new Color(0x00,0xB4,0xD8);
    private static final Color CLR_TEXT_LIGHT = Color.WHITE;
    private static final Color CLR_TEXT_DARK  = new Color(0x02,0x3E,0x8A);

    public JTextField UserNameField;
    public JPasswordField PasswordField;
    public JButton ButtonLogin;	

    public login() {
        // Thiết lập giao diện FlatLaf Theme 
        FlatCyanLightIJTheme.setup();
        UIManager.put("Button.arc", 18);
        UIManager.put("Component.arc", 18);
        UIManager.put("TextComponent.arc", 14);
        UIManager.put("ScrollBar.showButtons", true);
        UIManager.put("Component.focusWidth", 1);
        UIManager.put("Component.innerFocusWidth", 0);

        setTitle("Hana Hotel — Đăng nhập");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //Panel trái (Logo + màu thương hiệu) =====
        JPanel left = new JPanel(new BorderLayout());
        left.setPreferredSize(new Dimension(230, 400));
        left.setBackground(CLR_SIDEBAR);

        JLabel logo = new JLabel(loadIcon("/img/xoap_logo.png", 400, 330));
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        left.add(logo, BorderLayout.CENTER);

        JLabel lblHotel = new JLabel("HANA HOTEL", SwingConstants.CENTER);
        lblHotel.setForeground(Color.WHITE);
        lblHotel.setFont(lblHotel.getFont().deriveFont(Font.BOLD, 18f));
        left.add(lblHotel, BorderLayout.SOUTH);
        add(left, BorderLayout.WEST);

        // ===== 3️⃣ Panel phải (form đăng nhập) =====
        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(new Color(0xF7,0xFB,0xFF));
        add(right, BorderLayout.CENTER);

        JLabel title = new JLabel("ĐĂNG NHẬP HỆ THỐNG", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(CLR_TEXT_DARK);
        title.setBorder(new EmptyBorder(20, 0, 10, 0));
        right.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(new EmptyBorder(10, 40, 10, 40));
        right.add(form, BorderLayout.CENTER);

        GridBagConstraints gc = new GridBagConstraints();
        gc.gridx = 0; gc.gridy = 0;
        gc.anchor = GridBagConstraints.WEST;
        gc.insets = new Insets(0, 0, 5, 0);

        JLabel userLabel = new JLabel("TÊN ĐĂNG NHẬP");
        userLabel.setForeground(CLR_TEXT_DARK);
        userLabel.setFont(userLabel.getFont().deriveFont(Font.BOLD, 13f));
        form.add(userLabel, gc);

        gc.gridy++;
        UserNameField = createField("Nhập tên đăng nhập");
        gc.insets = new Insets(0, 0, 15, 0);
        form.add(UserNameField, gc);

        gc.gridy++;
        JLabel passLabel = new JLabel("MẬT KHẨU");
        passLabel.setForeground(CLR_TEXT_DARK);
        passLabel.setFont(passLabel.getFont().deriveFont(Font.BOLD, 13f));
        gc.insets = new Insets(0, 0, 5, 0);
        form.add(passLabel, gc);

        gc.gridy++;
        PasswordField = createPasswordField("Nhập mật khẩu");
        form.add(PasswordField, gc);

        // ===== 4️⃣ Nút đăng nhập =====
        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.setBorder(new EmptyBorder(15, 0, 20, 0));

        ButtonLogin = new JButton("ĐĂNG NHẬP");
        ButtonLogin.setBackground(CLR_BTN_BG);
        ButtonLogin.setForeground(CLR_TEXT_LIGHT);
        ButtonLogin.setFont(ButtonLogin.getFont().deriveFont(Font.BOLD, 15f));
        ButtonLogin.setFocusPainted(false);
        ButtonLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        ButtonLogin.setPreferredSize(new Dimension(150, 40));
        bottom.add(ButtonLogin);
        right.add(bottom, BorderLayout.SOUTH);

        // Hover effect
        ButtonLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                ButtonLogin.setBackground(CLR_BTN_HOV);
            }
            @Override public void mouseExited(java.awt.event.MouseEvent e) {
                ButtonLogin.setBackground(CLR_BTN_BG);
            }
        });


    }

    // === Field có placeholder đẹp ===
    private JTextField createField(String placeholder) {
        JTextField f = new JTextField();
        f.putClientProperty("JTextField.placeholderText", placeholder);
        f.setPreferredSize(new Dimension(300, 38));
        f.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return f;
    }

    private JPasswordField createPasswordField(String placeholder) {
        JPasswordField f = new JPasswordField();
        f.putClientProperty("JTextField.placeholderText", placeholder);
        f.setPreferredSize(new Dimension(300, 38));
        f.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return f;
    }

    private void loginAction() {
    	System.out.println(">>> loginAction triggered!");
        String user = UserNameField.getText().trim();
        char[] pass = PasswordField.getPassword();

        if (user.isEmpty() || pass.length==0) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đủ thông tin!", "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean ok = "admin".equals(user) && "123".equals(new String(pass));
       	
			if (ok) {
            dispose();
            new home().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Sai tên đăng nhập hoặc mật khẩu!",
                    "Đăng nhập thất bại", JOptionPane.ERROR_MESSAGE);
        }

			Arrays.fill(pass, '\0');
        
    }

    private ImageIcon loadIcon(String path, int w, int h) {
        try {
            URL url = getClass().getResource(path);
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}
        return null;
    }

    public static void main(String[] args) {
    }
}
