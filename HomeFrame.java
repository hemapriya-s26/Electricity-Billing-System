import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    JButton addCustomerButton;
    JButton generateBillButton;
    JButton viewBillButton;
    JButton logoutButton;

    public HomeFrame() {

        setTitle("Electricity Billing System - Home");
        setSize(1000,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Title
        JLabel title = new JLabel("ELECTRICITY BILLING SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(250,40,500,40);
        add(title);

        // Buttons

        addCustomerButton = new JButton("Add Customer");
        addCustomerButton.setBounds(380,180,220,45);
        add(addCustomerButton);

        generateBillButton = new JButton("Generate Bill");
        generateBillButton.setBounds(380,250,220,45);
        add(generateBillButton);

        viewBillButton = new JButton("View Bill");
        viewBillButton.setBounds(380,320,220,45);
        add(viewBillButton);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(380,390,220,45);
        add(logoutButton);

        // Button Actions

        addCustomerButton.addActionListener(e -> {
            dispose();
            new AddCustomerFrame();
        });

        // Logout - Close Application
        logoutButton.addActionListener(e -> {
            System.exit(0);
        });

        generateBillButton.addActionListener(e -> {
            dispose();
            new GenerateBillFrame();
        });

        viewBillButton.addActionListener(e -> {
            dispose();
            new ViewBillFrame();
        });

        setVisible(true);
    }
}