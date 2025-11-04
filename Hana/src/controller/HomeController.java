package controller;

import beanLogin.User;
import ui.CustomerForm;
import ui.IncomePanelView;
import ui.ServiceUI;
import ui.home;
import ui.login;
import app.InvoiceFrame;
import view.BookingUI;
//import view.BookingUI;
import view.RoomManagementUI;
//import view.RoomManagermentView;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

// FlatLaf
import com.formdev.flatlaf.FlatLightLaf;

import Model.role;
import Views.StaffView;

public class HomeController {

    private final home view;
    private static User currentUser;

    // Dùng CardLayout để thay thế StackPane của JavaFX
    private final CardLayout cardLayout;
    private final JPanel contentArea;

    private final Map<String, Supplier<JPanel>> screenFactories = new HashMap<>();
    private final Map<String, JPanel> screens = new HashMap<>();

    public HomeController(home view) {
        this.view = view;
        this.contentArea = view.contentArea;
        this.cardLayout = (CardLayout) contentArea.getLayout();

        // đăng ký các màn hình placeholder
        registerScreens();

        // gắn sự kiện
        wireEvents();
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        if (user != null) {
            view.lblUserName.setText(user.getUsername());
        }
        applyRolePermissions();
    }

    // Ẩn/hiện các nút theo role
    private void applyRolePermissions() {
        if (currentUser == null) return;
        String role = currentUser.getRole();
        if (role == null) return;

        if (role.equalsIgnoreCase("RECEPTION")) {
            view.btnManageEmployee.setVisible(false);
            view.btnReport.setVisible(false);
        } else if (role.equalsIgnoreCase("MANAGER")) {
            view.btnManageEmployee.setVisible(true);
            view.btnReport.setVisible(true);
        }
    }

    private void wireEvents() {
//         Sidebar buttons -> loadUI(...)
        view.btnManageRoom.addActionListener(e -> {
            try {
                JPanel manageRoomPanel = new RoomManagementUI();
                JPanel panel = new JPanel(new BorderLayout());
                contentArea.add(manageRoomPanel, "employee");
                cardLayout.show(contentArea, "employee");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view, "Không thể hiển thị màn hình quản lí phòng", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        view.btnBooking.addActionListener(e -> {
            try {
                JPanel bookingPanel = new BookingUI();  // Quản lí đăt phòng
                JPanel panel = new JPanel(new BorderLayout());
                contentArea.add(bookingPanel, "employee");
                cardLayout.show(contentArea, "employee");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view, "Không thể hiển thị màn hình quản lí đặt phòng", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        view.btnCustomer.addActionListener(e -> {
            try {
                JPanel custommerPanel = new CustomerForm();   
//                JPanel panel = new JPanel(new BorderLayout());
                contentArea.add(custommerPanel, "employee");
                cardLayout.show(contentArea, "employee");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view, "Không thể hiển thị màn hình quản lí khách hàng", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        view.btnService.addActionListener(e -> {
            try {
                // ✅ Lấy role thật từ User (String)
                String userRole = currentUser.getRole();

                // ✅ Truyền role vào ServiceUI
                JPanel ServicePanel = new ServiceUI(userRole);

                contentArea.add(ServicePanel, "service");
                cardLayout.show(contentArea, "service");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view, "Không thể hiển thị màn quản lí dịch vụ", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        view.btnInvoice.addActionListener(e -> {
            try {
                // ===== Khởi tạo ConnectionProvider tại chỗ =====


                // ===== Tạo và gắn frame quản lý hóa đơn =====
                JPanel invoicePanel = new InvoiceFrame();
                JPanel panel = new JPanel(new BorderLayout());
                contentArea.add(invoicePanel, "invoice");
                cardLayout.show(contentArea, "invoice");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view,
                        "Không thể hiển thị màn quản lý hóa đơn",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

//        view.btnReport.addActionListener(e -> loadUI("report"));

        // Nút Quản lý nhân viên -> mở hẳn StaffView (JFrame)
        view.btnManageEmployee.addActionListener(e -> {
            try {
                JPanel staffPanel = new StaffView();  //Quản lí nhân viên
                
                contentArea.add(staffPanel, "employee");
                cardLayout.show(contentArea, "employee");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view, "Không thể hiển thị màn hình nhân viên từ JAR", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        
        view.btnReport.addActionListener(e -> {
            try {
                // Tạo panel doanh thu (IncomePanelView extends JPanel)
               JPanel incomePanel =new IncomePanelView();

                // Thêm vào contentArea
                contentArea.add(incomePanel, "report");
                cardLayout.show(contentArea, "report");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                    view,
                    "Không thể hiển thị màn quản lý doanh thu",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Logout icon
        view.logout.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                handleLogout();
            }
        });

        // Mở mặc định 1 màn (ví dụ "room")
        try {
            JPanel manageRoomjPanel = new RoomManagementUI();  // màn quản lý phòng
//            JPanel panel = new JPanel(new BorderLayout());
//            panel.add(manageRoomFrame.getContentPane(), BorderLayout.CENTER);
            contentArea.add(manageRoomjPanel, "room");
            cardLayout.show(contentArea, "room");
//            manageRoomjPanel.dispose();  // giải phóng frame gốc (chỉ giữ lại contentPane)
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view, 
                "Không thể hiển thị màn hình quản lý phòng mặc định", 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }

    private void handleLogout() {
        int ok = JOptionPane.showConfirmDialog(view,
                "Bạn có chắc muốn đăng xuất?", "Xác nhận",
                JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            // Quay lại Login
            login lv = new login();
            new LoginController(lv);
            lv.setVisible(true);

            // Đóng Home
            view.dispose();
        }
    }

    private void loadUI(String key) {
        if (!screens.containsKey(key)) {
            Supplier<JPanel> factory = screenFactories.get(key);
            JPanel panel = (factory != null)
                    ? factory.get()
                    : makePlaceholder("Không tìm thấy màn hình: " + key);

            contentArea.add(panel, key);
            screens.put(key, panel);
        }
        cardLayout.show(contentArea, key);
    }

    private void registerScreens() {
        // Các panel placeholder (sau này thay bằng panel thật)
        screenFactories.put("room",     () -> makePlaceholder("Màn hình Quản lý phòng"));
        screenFactories.put("booking",  () -> makePlaceholder("Màn hình Quản lý đặt phòng"));
        screenFactories.put("customer", () -> makePlaceholder("Màn hình Quản lý khách hàng"));
        screenFactories.put("service",  () -> makePlaceholder("Màn hình Quản lý dịch vụ"));
        screenFactories.put("invoice",  () -> makePlaceholder("Màn hình Quản lý hóa đơn"));
        screenFactories.put("report",   () -> makePlaceholder("Màn hình Thống kê doanh thu"));
        // employee sẽ load từ JAR riêng khi bấm nút
    }

    private JPanel makePlaceholder(String text) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        JLabel l = new JLabel(text);
        l.setFont(l.getFont().deriveFont(Font.PLAIN, 18f));
        p.add(l);
        return p;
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
