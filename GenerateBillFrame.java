import javax.swing.*;

public class GenerateBillFrame extends JFrame {

    JTextField customerIdField, nameField, meterField, unitsField;
    JLabel resultLabel;

    public GenerateBillFrame() {

        setTitle("Generate Electricity Bill");
        setSize(450, 450);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("GENERATE ELECTRICITY BILL");
        title.setBounds(90, 20, 300, 30);
        add(title);

        JLabel idLabel = new JLabel("Customer ID:");
        idLabel.setBounds(50, 80, 120, 25);
        add(idLabel);

        customerIdField = new JTextField();
        customerIdField.setBounds(180, 80, 180, 25);
        add(customerIdField);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(180, 115, 100, 25);
        add(searchButton);

        JLabel nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(50, 160, 120, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(180, 160, 180, 25);
        nameField.setEditable(false);
        add(nameField);

        JLabel meterLabel = new JLabel("Meter Number:");
        meterLabel.setBounds(50, 200, 120, 25);
        add(meterLabel);

        meterField = new JTextField();
        meterField.setBounds(180, 200, 180, 25);
        meterField.setEditable(false);
        add(meterField);

        JLabel unitsLabel = new JLabel("Units Consumed:");
        unitsLabel.setBounds(50, 240, 120, 25);
        add(unitsLabel);

        unitsField = new JTextField();
        unitsField.setBounds(180, 240, 180, 25);
        add(unitsField);

        JButton calculateButton = new JButton("Calculate Bill");
        calculateButton.setBounds(150, 290, 150, 30);
        add(calculateButton);

        resultLabel = new JLabel("Total Bill: ₹0");
        resultLabel.setBounds(150, 340, 200, 30);
        add(resultLabel);

        // Search Customer
        searchButton.addActionListener(e -> {

            String id = customerIdField.getText();

            Customer c = Customer.findCustomer(id);

            if (c != null) {
                nameField.setText(c.getName());
                meterField.setText(c.getMeterNumber());
            } else {
                JOptionPane.showMessageDialog(this,
                    "Customer Not Found!");

                nameField.setText("");
                meterField.setText("");
            }
        });

        // Calculate Bill
        calculateButton.addActionListener(e -> {

            try {

                if (nameField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "Please search for a customer first!");
                    return;
                }

                int units = Integer.parseInt(unitsField.getText());

                if (units < 0) {
                    JOptionPane.showMessageDialog(this,
                        "Units cannot be negative!");
                    return;
                }

                double bill;

                if (units <= 100) {
                    bill = units * 2;
                }
                else if (units <= 200) {
                    bill = (100 * 2) + (units - 100) * 3;
                }
                else {
                    bill = (100 * 2) + (100 * 3)
                           + (units - 200) * 5;
                }

                // Save generated bill
Customer c = Customer.findCustomer(
    customerIdField.getText()
);

Bill.addBill(new Bill(
    c.getCustomerId(),
    c.getName(),
    c.getMeterNumber(),
    units,
    bill
));

// Display bill
resultLabel.setText("Total Bill: ₹" + bill);

JOptionPane.showMessageDialog(this,
    "Electricity Bill: ₹" + bill);
            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                    "Please enter valid electricity units!");
            }
        });
        //Back Button
        JButton backButton = new JButton("Back");
backButton.setBounds(170, 390, 100, 30);
add(backButton);

backButton.addActionListener(e -> {
    dispose();
    new HomeFrame();
});
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new GenerateBillFrame();
    }
}