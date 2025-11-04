package controller;

import ui.login;
import ui.home;           // nếu muốn mở Home Swing sau đăng nhập
import logic.AuthLogic;
import beanLogin.User;

import javax.swing.*;
import java.util.Arrays;

public class LoginController {

    private final login loginView;      // giữ đúng lớp bạn đang dùng (ui.login)
    private final AuthLogic authLogic;

    /* ====== Constructor mặc định: tự tạo view và logic ====== */
    public LoginController() {
        this(new login(), new AuthLogic());
        this.loginView.setSize(640,640);
        this.loginView.setLocationRelativeTo(null);
        this.loginView.setVisible(true);
    }

    /* ====== Constructor có tham số: tái sử dụng từ nơi khác (FIX lỗi constructor undefined) ====== */
    public LoginController(login loginView) {
        this(loginView, new AuthLogic());
    }

    /* ====== Constructor full: inject được cả view và logic (dễ unit test / thay thế logic) ====== */
    public LoginController(login loginView, AuthLogic authLogic) {
        this.loginView = loginView;
        this.authLogic = authLogic;

        // Gán sự kiện
        this.loginView.ButtonLogin.addActionListener(e -> loginAction());
        this.loginView.UserNameField.addActionListener(e -> loginAction());
        this.loginView.PasswordField.addActionListener(e -> loginAction());

        // Enter = nhấn nút Login
        if (this.loginView.getRootPane() != null) {
            this.loginView.getRootPane().setDefaultButton(this.loginView.ButtonLogin);
        }

        // Hiển thị
        this.loginView.setLocationRelativeTo(null);
        this.loginView.setVisible(true);
    }

    private void loginAction() {
        String username = loginView.UserNameField.getText().trim();
        char[] passChars = loginView.PasswordField.getPassword();

        if (username.isEmpty() || passChars.length == 0) {
            showError("Vui lòng nhập đủ username và password.");
            return;
        }

        try {
            String password = new String(passChars);
            User user = authLogic.login(username, password);   // gọi AuthLogic trong JAR của bạn

            // Dọn sạch password trong bộ nhớ
            Arrays.fill(passChars, '\0');
            password = null;

            if (user != null) {
                // Đăng nhập OK
                openHomeView(user);
                loginView.dispose(); // đóng cửa sổ login
            } else {
                // Sai thông tin
                showError("Sai tài khoản hoặc mật khẩu. Vui lòng nhập lại!");
                loginView.UserNameField.setText("");
                loginView.PasswordField.setText("");
                loginView.UserNameField.requestFocus();
            }
        } catch (Exception ex) {
            // Phòng khi AuthLogic ném exception (SQL, IO, v.v.)
            showError("Có lỗi xảy ra khi đăng nhập. Chi tiết: " + ex.getMessage());
        } finally {
            // đảm bảo xoá pass
            Arrays.fill(passChars, '\0');
        }
    }

    private void openHomeView(User user) {
        // Tạo Home (ui.home) và truyền thông tin user
        home homeFrame = new home();
        // Nếu ui.home có JLabel hiển thị tên user:
        if (homeFrame.lblUserName != null) {
            homeFrame.lblUserName.setText(user.getUsername());
        }
        HomeController controller = new HomeController(homeFrame);
        controller.setCurrentUser(user);

        homeFrame.setLocationRelativeTo(null);
        homeFrame.setVisible(true);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(loginView, message, "Thông báo", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginController::new);
        
    }
}


 