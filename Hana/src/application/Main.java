package application;

import javax.swing.SwingUtilities;
import controller.LoginController;

/**
 * 
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginController();  // khởi tạo và hiển thị giao diện đăng nhập
        });
    }
}
