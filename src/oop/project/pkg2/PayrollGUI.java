
package oop.project.pkg2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PayrollGUI extends JFrame {

    
    public PayrollGUI() {
        setTitle("Employee Payroll System - Login");
        setSize(400, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        showLoginPage();
    }

    private void showLoginPage() {
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(null);
        loginPanel.setBackground(new Color(240, 240, 240));

        JPanel cardPanel = new JPanel(null);
        cardPanel.setBounds(70, 30, 260, 400);
        cardPanel.setBackground(new Color(125, 205, 210));
        loginPanel.add(cardPanel);

        String imagePath = "C:\\Users\\SABIC-Recreation\\OneDrive - Institute of Business Administration\\Laptop - Latitude 7480\\Documents\\OOP LABS\\IMAGES OF OOP PROJECT GUI\\worker-employee-businessman-avatar-profile-icon-vector.jpg"; // ← ← ← PASTE YOUR PATH HERE
        JLabel avatar = new JLabel(new ImageIcon(imagePath));
        avatar.setBounds(85, -30, 90, 90);
        cardPanel.add(avatar);

        // Tab-like Login / Sign Up (UI only)
        JLabel loginTab = new JLabel("Login");
        loginTab.setBounds(60, 50, 60, 30);
        loginTab.setForeground(Color.WHITE);
        loginTab.setFont(new Font("SansSerif", Font.BOLD, 14));
        cardPanel.add(loginTab);

        JLabel signUpTab = new JLabel("Sign Up");
        signUpTab.setBounds(140, 50, 60, 30);
        signUpTab.setForeground(new Color(220, 240, 255));
        signUpTab.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cardPanel.add(signUpTab);

        // Username field
        JTextField userField = new JTextField();
        userField.setBounds(30, 100, 200, 30);
        userField.setBorder(BorderFactory.createTitledBorder("Username or Email"));
        cardPanel.add(userField);

        // Password field
        JPasswordField passField = new JPasswordField();
        passField.setBounds(30, 150, 200, 30);
        passField.setBorder(BorderFactory.createTitledBorder("Password"));
        cardPanel.add(passField);

        // Remember me checkbox
        JCheckBox remember = new JCheckBox("Keep me signed in");
        remember.setBounds(30, 190, 200, 20);
        remember.setOpaque(false);
        remember.setForeground(Color.WHITE);
        cardPanel.add(remember);

        // Sign In button
        JButton loginBtn = new JButton("Sign In");
        loginBtn.setBounds(70, 230, 120, 30);
        loginBtn.setBackground(Color.WHITE);
        loginBtn.setForeground(new Color(33, 150, 243));
        loginBtn.setFocusPainted(false);
        cardPanel.add(loginBtn);

        // Forgot Password
        JLabel forgot = new JLabel("Forgot Your Password?");
        forgot.setFont(new Font("SansSerif", Font.PLAIN, 11));
        forgot.setForeground(Color.WHITE);
        forgot.setBounds(65, 270, 150, 20);
        cardPanel.add(forgot);

        // Handle login
        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            if (user.equals("admin") && pass.equals("admin123")) {
                showDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setContentPane(loginPanel);
        revalidate();
    }



    private void showDashboard() {
        setTitle("Employee Payroll System - Dashboard");
        setSize(900, 600);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.PLAIN, 14));

        tabs.addTab("Add Employee", createAddEmployeePanel());
        tabs.addTab("View Employee", createPlaceholderPanel("View Employee"));
        tabs.addTab("Update/Delete", createPlaceholderPanel("Update/Delete"));
        tabs.addTab("Payroll", createPlaceholderPanel("Payroll"));
        tabs.addTab("Payslip", createPlaceholderPanel("Payslip"));

        setContentPane(tabs);
        revalidate();
    }

    private JPanel createAddEmployeePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(255, 253, 245));
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel title = new JLabel("Add New Employee");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(new Color(96, 125, 139));

        JTextField tfId = new JTextField(15);
        JTextField tfName = new JTextField(15);
        JTextField tfDept = new JTextField(15);
        JTextField tfTax = new JTextField(15);
        JTextField tfJoinDate = new JTextField(15);
        JComboBox<String> empType = new JComboBox<>(new String[]{"Full Time", "Part Time", "Contract"});

        JButton addBtn = new JButton("Add Employee");
        addBtn.setBackground(new Color(129, 212, 250));
        addBtn.setBorder(BorderFactory.createLineBorder(new Color(33, 150, 243), 1));

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0; gbc.gridy = 0; panel.add(title, gbc);
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("ID: "), gbc);
        gbc.gridy++; panel.add(new JLabel("Name: "), gbc);
        gbc.gridy++; panel.add(new JLabel("Department: "), gbc);
        gbc.gridy++; panel.add(new JLabel("Tax Rate: "), gbc);
        gbc.gridy++; panel.add(new JLabel("Join Date: "), gbc);
        gbc.gridy++; panel.add(new JLabel("Type: "), gbc);

        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.gridx = 1; gbc.gridy = 1; panel.add(tfId, gbc);
        gbc.gridy++; panel.add(tfName, gbc);
        gbc.gridy++; panel.add(tfDept, gbc);
        gbc.gridy++; panel.add(tfTax, gbc);
        gbc.gridy++; panel.add(tfJoinDate, gbc);
        gbc.gridy++; panel.add(empType, gbc);

        gbc.gridx = 1; gbc.gridy++; panel.add(addBtn, gbc);

        return panel;
    }

    private JPanel createPlaceholderPanel(String name) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(250, 250, 250));
        panel.setLayout(new BorderLayout());
        JLabel label = new JLabel(name + " Panel", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.PLAIN, 18));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PayrollGUI().setVisible(true));
    }
}