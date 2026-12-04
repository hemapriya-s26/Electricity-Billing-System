import javax.swing.*;
import java.awt.*;

public class ViewBillFrame extends JFrame {

    JTextField idField;
    JTextArea billArea;

    public ViewBillFrame() {

        setTitle("View Electricity Bill");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("VIEW ELECTRICITY BILL");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(150, 30, 350, 40);
        add(title);

        JLabel idLabel = new JLabel("Customer ID:");
        idLabel.setBounds(80, 100, 120, 30);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(200, 100, 180, 30);
        add(idField);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(400, 100, 100, 30);
        add(searchButton);

        billArea = new JTextArea();
        billArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(billArea);
        scroll.setBounds(80, 160, 420, 200);
        add(scroll);

        JButton backButton = new JButton("Back");
        backButton.setBounds(230, 390, 120, 35);
        add(backButton);

        // Search Bill
        searchButton.addActionListener(e -> {

            String id = idField.getText().trim();

            billArea.setText("");

            boolean found = false;

            for (Bill b : Bill.getBills()) {

                if (b.getCustomerId().equals(id)) {

                    billArea.append(
                        "Customer ID: " + b.getCustomerId() + "\n"
                    );

                    billArea.append(
                        "Customer Name: " + b.getCustomerName() + "\n"
                    );

                    billArea.append(
                        "Meter Number: " + b.getMeterNumber() + "\n"
                    );

                    billArea.append(
                        "Units Consumed: " + b.getUnits() + "\n"
                    );

                    billArea.append(
                        "Total Bill: Rs. " + b.getAmount() + "\n"
                    );

                    billArea.append(
                        "----------------------------\n"
                    );

                    found = true;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this,
                    "No Bill Found!");
            }
        });

        // Back Button
        backButton.addActionListener(e -> {
            dispose();
            new HomeFrame();
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ViewBillFrame();
    }
}