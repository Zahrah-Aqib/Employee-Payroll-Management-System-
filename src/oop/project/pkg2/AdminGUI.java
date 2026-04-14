package oop.project.pkg2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import java.net.URL;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

abstract class Employee 
{
    private String employeeID, name, department, joindate;
    private double tax, bonus;

    public Employee(String employeeID, String name, String department, double tax, String joindate) 
    {
        this.employeeID = employeeID;
        this.name = name;
        this.department = department;
        this.tax = tax;
        this.joindate = joindate;
        this.bonus = 0;
    }

    public String getemployeeID() 
    {
        return employeeID;
    }

    public String getname()
    {
        return name;
    }

    public String getdepartment() 
    {
        return department;
    }

    public double gettax() 
    {
        return tax;
    }

    public String getjoindate() 
    {
        return joindate;
    }

    public double getbonus() 
    {
        return bonus;
    }

    public void setbonus(double bonus) 
    {
        this.bonus = bonus;
    }

    public String getDetails() 
    {
        return employeeID + ", " + name + ", " + department + ", " + tax + ", " + joindate;
    }

    public abstract double calculatesalary();
}

class FullTimeEmployee extends Employee
{

    private double basicsalary;

    public FullTimeEmployee(String id, String name, String dept, double tax, String date, double salary) 
    {
        super(id, name, dept, tax, date);
        this.basicsalary = salary;
    }

    public double getbasesalary() 
    {
        return basicsalary;
    }

    public double calculatesalary() 
    {
        return basicsalary + getbonus() - (basicsalary * gettax());
    }

    public String getDetails() 
    {
        return super.getDetails() + ", " + basicsalary;
    }
}

class PartTimeEmployee extends Employee 
{

    private int hoursworked;
    private double hourlyrate;

    public PartTimeEmployee(String id, String name, String dept, double tax, String date, int hours, double rate) 
    {
        super(id, name, dept, tax, date);
        this.hoursworked = hours;
        this.hourlyrate = rate;
    }

    public int gethours() 
    {
        return hoursworked;
    }

    public double getwages()
    {
        return hourlyrate;
    }

    public double calculatesalary() 
    {
        return hoursworked * hourlyrate;
    }

    public String getDetails() 
    {
        return super.getDetails() + ", " + hoursworked + ", " + hourlyrate;
    }
}

class ContractEmployee extends Employee 
{

    private double baseSalary;
    private int contractDuration;

    public ContractEmployee(String id, String name, String dept, double tax, String date, double salary, int duration) 
    {
        super(id, name, dept, tax, date);
        this.baseSalary = salary;
        this.contractDuration = duration;
    }

    public double getbasesalary() 
    {
        return baseSalary;
    }

    public int contractDuration() 
    {
        return contractDuration;
    }

    public double calculatesalary() 
    {
        return baseSalary + getbonus() - (baseSalary * gettax());
    }

    public String getDetails() 
    {
        return super.getDetails() + ", " + baseSalary + ", " + contractDuration;
    }
}

class PayrollManager 
{
    public void calculatebonus(Employee emp)
    {
        if (emp instanceof FullTimeEmployee) 
        {
            emp.setbonus(2000);
        }
        else if (emp instanceof PartTimeEmployee) 
        {
            emp.setbonus(500);
        }
        else if (emp instanceof ContractEmployee)
        {
            emp.setbonus(1000);
        }
    }

    public double TaxDeduction(Employee emp)
    {
        if (emp instanceof FullTimeEmployee f) 
        {
            return f.getbasesalary() * f.gettax();
        } 
        else if (emp instanceof ContractEmployee c) 
        {
            return c.getbasesalary() * c.gettax();
        } 
        else 
        {
            PartTimeEmployee p = (PartTimeEmployee) emp;
            return p.gethours() * p.getwages() * p.gettax();
        }
    }
}

class PayslipGenerator 
{
    public static String generatePayslip(Employee emp) 
    {
        PayrollManager p = new PayrollManager();
        double basesal = 0;
        if (emp instanceof FullTimeEmployee f) 
        {
            basesal = ((FullTimeEmployee) emp).getbasesalary();
        } 
        else if (emp instanceof ContractEmployee c) 
        {
            basesal = ((ContractEmployee) emp).getbasesalary();
        } 
        else if(emp instanceof PartTimeEmployee){
            basesal = ((PartTimeEmployee) emp).gethours() * ((PartTimeEmployee) emp).getwages();
        }
        double bonus = emp.getbonus();
        double deduction = p.TaxDeduction(emp);
        double netSalary = basesal - deduction + bonus;

        return "=== PAYSLIP ===\n"
            + "ID: " + emp.getemployeeID() + "\n"
            + "Name: " + emp.getname() + "\n"
            + "Department: " + emp.getdepartment() + "\n"
            + "Join Date: " + emp.getjoindate() + "\n"
            + "Salary: " + basesal + "\n"
            + "Bonus: " + bonus + "\n"
            + "Tax Amount: " + deduction + "\n"
            + "Net Salary: " + netSalary + "\n";
    }
    }

public class AdminGUI extends JFrame 
{
    public AdminGUI() 
    {
        setTitle("Employee Payroll System - Admin Login");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        showLoginPage();
    }

    private void showLoginPage() 
    {
        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel leftPanel = new JPanel() 
        {
            protected void paintComponent(Graphics g) 
            {
                super.paintComponent(g);
                try 
                {
                    Image image = new ImageIcon("C:\\Users\\SABIC-Recreation\\Downloads\\picture to add on side-Photoroom.jpg").getImage();
                    g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
                }
                catch (Exception e) 
                {
                    setBackground(Color.LIGHT_GRAY);
                }
            }
        };
        leftPanel.setPreferredSize(new Dimension(450, 600));

        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setPreferredSize(new Dimension(450, 600));
        rightPanel.setBackground(new Color(105, 106, 186));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        try 
        {
            ImageIcon icon = new ImageIcon("C:\\Users\\SABIC-Recreation\\Downloads\\title-Photoroom (1).jpg");
            Image scaledImage = icon.getImage().getScaledInstance(300, 150, Image.SCALE_SMOOTH);
            JLabel iconLabel = new JLabel(new ImageIcon(scaledImage));
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            rightPanel.add(iconLabel, gbc);
        } 
        catch (Exception e) 
        {
        }

        JLabel titleLabel = new JLabel("Sign In");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 26));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(new Color(255, 215, 0));
        gbc.gridy = 1;
        rightPanel.add(titleLabel, gbc);

        try 
        {
            ImageIcon personIconImg = new ImageIcon(
                    new URL("https://cdn-icons-png.flaticon.com/512/847/847969.png")
            );
            Image personScaled = personIconImg.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            JLabel personIcon = new JLabel(new ImageIcon(personScaled));
            gbc.gridy = 2;
            gbc.gridx = 0;
            gbc.gridwidth = 1;
            rightPanel.add(personIcon, gbc);
        } 
        catch (Exception e)
        {
        }

        JTextField userField = new JTextField();
        userField.setBorder(BorderFactory.createTitledBorder("Username"));
        gbc.gridx = 1;
        rightPanel.add(userField, gbc);

        try 
        {
            ImageIcon lockIconImg = new ImageIcon(
                    new URL("https://cdn-icons-png.flaticon.com/512/483/483408.png")
            );
            Image lockScaled = lockIconImg.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            JLabel lockIcon = new JLabel(new ImageIcon(lockScaled));
            gbc.gridy = 3;
            gbc.gridx = 0;
            rightPanel.add(lockIcon, gbc);
        } 
        catch (Exception e) 
        {
        }

        JPasswordField passField = new JPasswordField();
        passField.setEchoChar('\u2022');

        JPanel passContainer = new JPanel(new BorderLayout());
        passContainer.setBorder(BorderFactory.createTitledBorder("Password"));
        passContainer.setBackground(Color.WHITE);
        passField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        passContainer.add(passField, BorderLayout.CENTER);

        try 
        {
            ImageIcon eyeOpen = new ImageIcon(
                    new URL("https://cdn-icons-png.flaticon.com/512/159/159604.png")
            );
            ImageIcon eyeClosed = new ImageIcon(
                    new URL("https://cdn-icons-png.flaticon.com/512/565/565655.png")
            );
            Image openScaled = eyeOpen.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            Image closedScaled = eyeClosed.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);

            JLabel toggleEye = new JLabel(new ImageIcon(closedScaled));
            toggleEye.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            toggleEye.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
            passContainer.add(toggleEye, BorderLayout.EAST);

            toggleEye.addMouseListener(new MouseAdapter() 
            {
                boolean visible = false;

                public void mouseClicked(MouseEvent e) 
                {
                    visible = !visible;
                    passField.setEchoChar(visible ? (char) 0 : '\u2022');
                    toggleEye.setIcon(new ImageIcon(visible ? openScaled : closedScaled));
                }
            });
        }
        catch (Exception e) 
        {
            System.err.println("Failed to load eye icons: " + e.getMessage());
        }

        gbc.gridx = 1;
        rightPanel.add(passContainer, gbc);

        JCheckBox remember = new JCheckBox("Keep me signed in");
        remember.setBackground(new Color(105, 106, 186));
        remember.setForeground(Color.WHITE);
        gbc.gridy = 4;
        gbc.gridx = 1;
        rightPanel.add(remember, gbc);

        JButton loginBtn = createStyledButton("LOGIN");
        loginBtn.setBackground(new Color(35, 36, 100));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        loginBtn.setFocusPainted(false);
        gbc.gridy = 5;
        gbc.gridx = 1;
        rightPanel.add(loginBtn, gbc);

        loginBtn.addMouseListener(new java.awt.event.MouseAdapter() 
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                loginBtn.setBackground(new Color(60, 61, 120));
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) 
            {
                loginBtn.setBackground(new Color(35, 36, 100));
            }
        });

        loginBtn.addActionListener(e -> 
{
    String user = userField.getText();
    String pass = new String(passField.getPassword());

    if (user.equals("admin") && pass.equals("admin123")) 
    {
        showDashboard();
    }
    else
    {
        try 
        {
            ImageIcon invalidIcon = new ImageIcon("C:\\Users\\SABIC-Recreation\\Downloads\\accessdenied.jpg");
            Image img = invalidIcon.getImage().getScaledInstance(400, 300, Image.SCALE_SMOOTH);
            invalidIcon = new ImageIcon(img);
             JLabel label = new JLabel(invalidIcon);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setVerticalAlignment(SwingConstants.CENTER);

            JOptionPane.showMessageDialog(
                this,
                label, 
                "", 
                JOptionPane.PLAIN_MESSAGE
            );
        } 
        catch (Exception imgEx)
        {
            System.err.println("Failed to load access denied icon: " + imgEx.getMessage());
        }
    }
});

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
        revalidate();
    }

    private void showDashboard() 
    {
        setTitle("Employee Payroll System - Dashboard");
        setSize(900, 600);
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tabs.addTab("Add Employee", createAddEmployeePanel());
        tabs.addTab("View Employee", createViewEmployeePanel());
        tabs.addTab("Update Employee", createUpdatePanel());
        tabs.addTab("Delete Employee", createDeletePanel());
        tabs.addTab("Payroll", createPayrollPanel());
        tabs.addTab("Payslip", createPayslipPanel());
        setContentPane(tabs);
        revalidate();
    }

    
    private JPanel createAddEmployeePanel() 
    {
    GradientPanel outerPanel = new GradientPanel(); 
    outerPanel.setLayout(new BorderLayout());
    outerPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60)); 

    JPanel borderedFormPanel = new JPanel(new BorderLayout());
    borderedFormPanel.setOpaque(false);
    borderedFormPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(120,110,180), 5),
            "Add Employee Form",
            0, 0, new Font("SansSerif", Font.BOLD, 16), new Color(35,36,100)
        ),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)  
    ));

    JPanel formPanel = new JPanel(new GridBagLayout());
    formPanel.setOpaque(false);

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 8, 12, 8);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1.0;

    JTextField tfId = new RoundedTextField(10);
    JTextField tfName = new RoundedTextField(10);
    JTextField tfDept = new RoundedTextField(10);
    JTextField tfTax = new RoundedTextField(10);
    JTextField tfDate = new RoundedTextField(10);
    JComboBox<String> empType = new JComboBox<>(new String[]{"FullTime", "PartTime", "Contract"});

    int row = 0;
    addLabelIconRow(formPanel, "🆔 ID:", tfId, gbc, row++);
    addLabelIconRow(formPanel, "👤 Name:", tfName, gbc, row++);
    addLabelIconRow(formPanel, "🏢 Department:", tfDept, gbc, row++);
    addLabelIconRow(formPanel, "💰 Tax Rate:", tfTax, gbc, row++);
    addLabelIconRow(formPanel, "📅 Join Date (YYYY-MM-DD):", tfDate, gbc, row++);
    addLabelIconRow(formPanel, "💼 Type:", empType, gbc, row++);

    JButton addBtn = createStyledButton2("Add Employee");

    gbc.gridx = 0;
    gbc.gridy = row;
    gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    formPanel.add(addBtn, gbc);

    JPanel centerWrapper = new JPanel(new GridBagLayout());
    centerWrapper.setOpaque(false);

    GridBagConstraints centerGbc = new GridBagConstraints();
    centerGbc.gridx = 0;
    centerGbc.gridy = 0;
    centerGbc.weightx = 1.0;
    centerGbc.weighty = 1.0;
    centerGbc.anchor = GridBagConstraints.CENTER;
    centerGbc.fill = GridBagConstraints.NONE;

    centerWrapper.add(formPanel, centerGbc);

    borderedFormPanel.setLayout(new GridBagLayout());
    borderedFormPanel.add(centerWrapper, centerGbc);

    outerPanel.add(borderedFormPanel,BorderLayout.CENTER);

    addBtn.addActionListener(e -> 
    {
        try 
        {
            String id = tfId.getText();
            String name = tfName.getText();
            String dept = tfDept.getText();
            double tax = Double.parseDouble(tfTax.getText());
            String date = tfDate.getText();
            String type = (String) empType.getSelectedItem();
            Employee emp;

            if ("FullTime".equals(type)) 
            {
                double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Base Salary:"));
                emp = new FullTimeEmployee(id, name, dept, tax, date, salary);
            }
            else if ("PartTime".equals(type)) 
            {
                int hours = Integer.parseInt(JOptionPane.showInputDialog("Enter Hours Worked:"));
                double rate = Double.parseDouble(JOptionPane.showInputDialog("Enter Hourly Rate:"));
                emp = new PartTimeEmployee(id, name, dept, tax, date, hours, rate);
            }
            else
            {
                double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Base Salary:"));
                int duration = Integer.parseInt(JOptionPane.showInputDialog("Enter Contract Duration:"));
                emp = new ContractEmployee(id, name, dept, tax, date, salary, duration);
            }

            try (PrintWriter out = new PrintWriter(new FileWriter(type + "Employee.txt", true))) 
            {
                out.println(emp.getDetails());
            }

            JOptionPane.showMessageDialog(formPanel, "Employee added successfully!");
        } 
        catch (Exception ex)
        {
            JOptionPane.showMessageDialog(formPanel, "Error: " + ex.getMessage());
        }
    });

    return outerPanel;
}
    
    private static final int TEXT_FIELD_WIDTH = 900;
    private static final int TEXT_FIELD_HEIGHT = 36;

private void addLabelIconRow(JPanel panel, String labelText, JComponent field, GridBagConstraints gbc, int row)
{
    JLabel label = new JLabel(labelText);
    label.setFont(new Font("Segoe UI Emoji", Font.BOLD, 16));
    label.setForeground(new Color(40, 30, 90));

    label.setPreferredSize(new Dimension(150, 30));  

    gbc.gridx = 0;
    gbc.gridy = row;
    gbc.weightx = 0.0;
    gbc.anchor = GridBagConstraints.WEST;
    gbc.fill = GridBagConstraints.NONE;
    gbc.insets = new Insets(12, 12, 12, 70  ); 
    panel.add(label, gbc);

    gbc.gridx = 1;
    gbc.weightx = 1.0;
    gbc.anchor = GridBagConstraints.WEST;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(12, 0, 12, 5); 
    panel.add(field, gbc);
}

    class GradientPanel extends JPanel 
    {
    @Override
    protected void paintComponent(Graphics g) 
    {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int w = getWidth();
        int h = getHeight();
        Color top = new Color(200, 190, 250);     
        Color bottom = new Color(180, 170, 230);  
        GradientPaint gp = new GradientPaint(0, 0, top, 0, h, bottom);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
    }
}

    class RoundedTextField extends JTextField 
    {
    public RoundedTextField(int size) 
    {
        super(size);
        setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        setOpaque(false);
    }

    @Override
    public Dimension getPreferredSize()
    {
        return new Dimension(TEXT_FIELD_WIDTH, TEXT_FIELD_HEIGHT);  // This will apply your width constant
    }

    @Override
    protected void paintComponent(Graphics g) 
    {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        super.paintComponent(g);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) 
    {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.GRAY);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
    }
}

    class RoundedButton extends JButton 
    {
    private Color bg;
    private Color hoverBg;
    private Color clickBg;
    private boolean hover = false;
    private boolean clicked = false;

    public RoundedButton(String text, Color bgColor) 
    {
        super(text);
        this.bg = bgColor;
        this.hoverBg = bgColor.brighter();
        this.clickBg = bgColor.darker();

        setFocusPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setForeground(Color.WHITE);
        setFont(new Font("SansSerif", Font.BOLD, 18));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() 
        {
            @Override
            public void mouseEntered(MouseEvent e) 
            {
                hover = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                hover = false;
                clicked = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) 
            {
                clicked = true;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e)
            {
                clicked = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) 
    {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (clicked)
        {
            g2.setColor(clickBg);
        }
        else if (hover)
        {
            g2.setColor(hoverBg);
        }
        else
        {
            g2.setColor(bg);
        }

        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
        super.paintComponent(g);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) 
    {
    }
}
    
    private JButton createStyledButton(String text) 
    {
    JButton btn = new RoundedButton(text, new Color(35, 36, 100)); 
    btn.setPreferredSize(new Dimension(100, 35));                   
    return btn;
}
    
    private JButton createStyledButton2(String text) 
    {
    JButton btn = new RoundedButton(text, new Color(35, 36, 100));  
    btn.setPreferredSize(new Dimension(250, 35));                   
    return btn;
}

    
    private JPanel createViewEmployeePanel() 
    {
    GradientPanel panel = new GradientPanel();
    panel.setLayout(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

    JPanel formPanel = new JPanel(new BorderLayout());
    formPanel.setOpaque(false); 
    formPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(120,110,180), 5), 
            "View Employee", 
            0, 0,
            new Font("SansSerif", Font.BOLD, 16),
            new Color(35, 36, 100) 
        ),
        BorderFactory.createEmptyBorder(20, 20, 20, 20) 
    ));

    JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    inputPanel.setOpaque(false);

    JLabel idLabel = new JLabel("Enter ID:");
    idLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

    JTextField tfId = new JTextField(12);
    JComboBox<String> empType = new JComboBox<>(new String[]{"FullTime", "PartTime", "Contract"});
    JButton viewBtn = createStyledButton("View");

    inputPanel.add(idLabel);
    inputPanel.add(tfId);
    inputPanel.add(empType);
    inputPanel.add(viewBtn);

    JTextArea area = new JTextArea(12, 50);
    area.setEditable(false);
    area.setFont(new Font("Monospaced", Font.PLAIN, 13));
    area.setBackground(Color.WHITE);
    JScrollPane scrollPane = new JScrollPane(area);

    formPanel.add(inputPanel, BorderLayout.NORTH);
    formPanel.add(scrollPane, BorderLayout.CENTER);

    panel.add(formPanel, BorderLayout.CENTER);

    viewBtn.addActionListener(e -> 
    {
        String id = tfId.getText().trim();
        String type = (String) empType.getSelectedItem();
        String file = type + "Employee.txt";

        findEmployeeById(file, id).ifPresentOrElse(data -> {
        StringBuilder sb = new StringBuilder();
        sb.append("Employee ID: ").append(data[0].trim()).append("\n");
        sb.append("Name: ").append(data[1].trim()).append("\n");
        sb.append("Department: ").append(data[2].trim()).append("\n");
        sb.append("Tax Rate: ").append(data[3].trim()).append("\n");
        sb.append("Join Date: ").append(data[4].trim()).append("\n");

        if (type.equals("FullTime")) {
            sb.append("Base Salary: ").append(data[5].trim()).append("\n");
        } else if (type.equals("PartTime")) {
            sb.append("Hours Worked: ").append(data[5].trim()).append("\n");
            sb.append("Hourly Rate: ").append(data[6].trim()).append("\n");
        } else {
            sb.append("Base Salary: ").append(data[5].trim()).append("\n");
            sb.append("Contract Duration: ").append(data[6].trim()).append(" months\n");
        }

        area.setText(sb.toString());
    }, () -> area.setText("Employee not found."));

    });
    
    return panel;
}

   private JPanel createUpdatePanel() {
    GradientPanel panel = new GradientPanel();
    panel.setLayout(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

    JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    formPanel.setOpaque(false);
    formPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(120, 110, 180), 5),
            "Update Employee",
            0, 0,
            new Font("SansSerif", Font.BOLD, 16),
            new Color(35, 36, 100)
        ),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    ));

    JTextField tfId = new JTextField(10);
    JComboBox<String> empType = new JComboBox<>(new String[]{"FullTime", "PartTime", "Contract"});
    JButton updateBtn = createStyledButton("Update");

    JLabel idLabel = new JLabel("Employee ID:");
    idLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
    formPanel.add(idLabel);
    formPanel.add(tfId);
    formPanel.add(empType);
    formPanel.add(updateBtn);
    panel.add(formPanel, BorderLayout.CENTER);

    updateBtn.addActionListener(e -> {
        String id = tfId.getText().trim();
        String type = (String) empType.getSelectedItem();
        String filename = type + "Employee.txt";
        File inputFile = new File(filename);
        File tempFile = new File("temp.txt");
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             PrintWriter writer = new PrintWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().startsWith(id + ",")) {
                    found = true;
                    String[] data = line.split(",");
                    String newName = JOptionPane.showInputDialog("Enter new name:", data[1].trim());
                    String newDept = JOptionPane.showInputDialog("Enter new department:", data[2].trim());
                    String newTax = JOptionPane.showInputDialog("Enter new tax rate:", data[3].trim());
                    String newDate = JOptionPane.showInputDialog("Enter new join date:", data[4].trim());
                    String updatedLine = "";

                    if (type.equals("FullTime")) {
                        String newSalary = JOptionPane.showInputDialog("Enter new base salary:", data[5].trim());
                        updatedLine = id + ", " + newName + ", " + newDept + ", " + newTax + ", " + newDate + ", " + newSalary;
                    } else if (type.equals("PartTime")) {
                        String newHours = JOptionPane.showInputDialog("Enter new hours worked:", data[5].trim());
                        String newRate = JOptionPane.showInputDialog("Enter new hourly rate:", data[6].trim());
                        updatedLine = id + ", " + newName + ", " + newDept + ", " + newTax + ", " + newDate + ", " + newHours + ", " + newRate;
                    } else {
                        String newSalary = JOptionPane.showInputDialog("Enter new base salary:", data[5].trim());
                        String newDuration = JOptionPane.showInputDialog("Enter new contract duration:", data[6].trim());
                        updatedLine = id + ", " + newName + ", " + newDept + ", " + newTax + ", " + newDate + ", " + newSalary + ", " + newDuration;
                    }

                    writer.println(updatedLine);
                } else {
                    writer.println(line);
                }
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(panel, "Error: " + ex.getMessage());
            return;
        }

        if (!inputFile.delete()) {
            JOptionPane.showMessageDialog(panel, "Failed to delete original file.");
            return;
        }

        if (!tempFile.renameTo(inputFile)) {
            JOptionPane.showMessageDialog(panel, "Failed to rename temp file.");
            return;
        }

        JOptionPane.showMessageDialog(panel, found ? "Updated successfully" : "Employee not found");
    });

    return panel;
}

   private JPanel createDeletePanel() {
    GradientPanel panel = new GradientPanel();
    panel.setLayout(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

    JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    formPanel.setOpaque(false);
    formPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(120, 110, 180), 5),
            "Delete Employee",
            0, 0,
            new Font("SansSerif", Font.BOLD, 16),
            new Color(35, 36, 100)
        ),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    ));

    JTextField tfId = new JTextField(10);
    JComboBox<String> empType = new JComboBox<>(new String[]{"FullTime", "PartTime", "Contract"});
    JButton deleteBtn = createStyledButton("Delete");

    JLabel idLabel = new JLabel("Employee ID:");
    idLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
    formPanel.add(idLabel);
    formPanel.add(tfId);
    formPanel.add(empType);
    formPanel.add(deleteBtn);
    panel.add(formPanel, BorderLayout.CENTER);

    deleteBtn.addActionListener(e -> {
        String id = tfId.getText().trim();
        String type = (String) empType.getSelectedItem();
        String filename = type + "Employee.txt";
        File inputFile = new File(filename);
        File tempFile = new File("temp.txt");
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             PrintWriter writer = new PrintWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().startsWith(id + ",")) {
                    writer.println(line);
                } else {
                    found = true;
                }
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(panel, "Error: " + ex.getMessage());
            return;
        }

        if (!inputFile.delete()) {
            JOptionPane.showMessageDialog(panel, "Failed to delete original file.");
            return;
        }

        if (!tempFile.renameTo(inputFile)) {
            JOptionPane.showMessageDialog(panel, "Failed to rename temp file.");
            return;
        }

        JOptionPane.showMessageDialog(panel, found ? "Deleted successfully" : "Employee not found");
    });

    return panel;
}

    
    private JPanel createPayrollPanel() 
    {
        GradientPanel panel = new GradientPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(120,110,180), 5),
                "Calculate Payroll",
                0, 0,
                new Font("SansSerif", Font.BOLD, 16),
                new Color(35, 36, 100)
            ),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        inputPanel.setOpaque(false);

        JLabel lbl = new JLabel("Enter ID:");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 14));

        JTextField tfId = new JTextField(10);
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"FullTime", "PartTime", "Contract"});
        JButton calcBtn = createStyledButton2("Calculate Payroll");

        inputPanel.add(lbl);
        inputPanel.add(tfId);
        inputPanel.add(typeBox);
        inputPanel.add(calcBtn);

        JTextArea resultArea = new JTextArea(10, 50);
        resultArea.setEditable(false);
        resultArea.setBackground(Color.WHITE);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(resultArea);

        formPanel.add(inputPanel, BorderLayout.NORTH);
        formPanel.add(scroll, BorderLayout.CENTER);
        panel.add(formPanel, BorderLayout.CENTER);

        calcBtn.addActionListener(e -> {
            String id = tfId.getText();
            String file = typeBox.getSelectedItem() + "Employee.txt";
            findEmployeeById(file, id).ifPresentOrElse(data -> {
            Employee emp = createEmployeeFromData(data, typeBox.getSelectedItem().toString());

            String[] options = {"Annual bonus", "Monthly Performance bonus"};
            int choice = JOptionPane.showOptionDialog(panel, "Choose bonus type:", "Bonus Option",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

            if (choice == 0) emp.setbonus(10000);
            else if (choice == 1) new PayrollManager().calculatebonus(emp);
            else emp.setbonus(0);

            double tax = new PayrollManager().TaxDeduction(emp);
            double net = emp.calculatesalary();

            StringBuilder sb = new StringBuilder();
            sb.append("Name: ").append(emp.getname()).append("\n");
            sb.append("Base Salary: ").append(
                emp instanceof FullTimeEmployee f ? f.getbasesalary() :
                emp instanceof ContractEmployee c ? c.getbasesalary() :
                ((PartTimeEmployee) emp).getwages() * ((PartTimeEmployee) emp).gethours()
            ).append("\n");
            sb.append("Tax Amount: ").append(tax).append("\n");
            sb.append("Bonus: ").append(emp.getbonus()).append("\n");
            sb.append("Net Salary: ").append(net);

            resultArea.setText(sb.toString());
        }, () -> resultArea.setText("Employee not found"));

        });

        return panel;
    }

    private JPanel createPayslipPanel() 
    {
        GradientPanel panel = new GradientPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60)); 

        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(120,110,180), 5),
                "Generate Payslip",
                0, 0,
                new Font("SansSerif", Font.BOLD, 16),
                new Color(35, 36, 100)
            ),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        inputPanel.setOpaque(false);

        JLabel idLabel = new JLabel("Enter ID:");
        idLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        JTextField tfId = new JTextField(10);
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"FullTime", "PartTime", "Contract"});
        JButton genBtn = createStyledButton2("Generate Payslip");

        inputPanel.add(idLabel);
        inputPanel.add(tfId);
        inputPanel.add(typeBox);
        inputPanel.add(genBtn);

        JTextArea payslipArea = new JTextArea(10, 50);
        payslipArea.setEditable(false);
        payslipArea.setBackground(Color.WHITE);
        payslipArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(payslipArea); 

        formPanel.add(inputPanel, BorderLayout.NORTH);
        formPanel.add(scrollPane, BorderLayout.CENTER); 
        panel.add(formPanel, BorderLayout.CENTER);

        genBtn.addActionListener(e -> 
        {
            String id = tfId.getText().trim();
            String file = typeBox.getSelectedItem() + "Employee.txt";

            findEmployeeById(file, id).ifPresentOrElse(data -> {
            Employee emp = createEmployeeFromData(data, typeBox.getSelectedItem().toString());
            String[] options = {"Annual bonus", "Monthly Performance bonus"};
            int choice = JOptionPane.showOptionDialog(panel, "Choose bonus type:", "Bonus Option",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

            if (choice == 0) emp.setbonus(10000);
            else if (choice == 1) new PayrollManager().calculatebonus(emp);
            else emp.setbonus(0);
            String slip = PayslipGenerator.generatePayslip(emp);
            payslipArea.setText(slip);
        }, () -> payslipArea.setText("Employee not found."));

        });

        return panel;
    }

    public static Employee createEmployeeFromData(String[] data, String type) {
        return switch (type) {
            case "FullTime" -> new FullTimeEmployee(data[0].trim(), data[1].trim(), data[2].trim(),
                    Double.parseDouble(data[3].trim()), data[4].trim(), Double.parseDouble(data[5].trim()));
            case "PartTime" -> new PartTimeEmployee(data[0].trim(), data[1].trim(), data[2].trim(),
                    Double.parseDouble(data[3].trim()), data[4].trim(),
                    Integer.parseInt(data[5].trim()), Double.parseDouble(data[6].trim()));
            default -> new ContractEmployee(data[0].trim(), data[1].trim(), data[2].trim(),
                    Double.parseDouble(data[3].trim()), data[4].trim(),
                    Double.parseDouble(data[5].trim()), Integer.parseInt(data[6].trim()));
        };
    }
    
    public static Optional<String[]> findEmployeeById(String filename, String id) {
        try (Scanner sc = new Scanner(new File(filename))) {
            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(",");
                if (data[0].trim().equals(id)) return Optional.of(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }


    
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> new AdminGUI().setVisible(true));
    }
}
