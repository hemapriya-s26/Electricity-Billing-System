
import javax.swing.*;
import java.awt.*;

public class AddCustomerFrame extends JFrame {

    JTextField idField;
    JTextField nameField;
    JTextField addressField;
    JTextField meterField;
    JTextField phoneField;

    public AddCustomerFrame() {

        setTitle("Add Customer");
        setSize(1000,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("ADD CUSTOMER");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(360,40,300,40);
        add(title);

        JLabel idLabel = new JLabel("Customer ID");
        idLabel.setBounds(250,140,120,30);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(400,140,250,30);
        add(idField);

        JLabel nameLabel = new JLabel("Customer Name");
        nameLabel.setBounds(250,190,120,30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(400,190,250,30);
        add(nameField);

        JLabel addressLabel = new JLabel("Address");
        addressLabel.setBounds(250,240,120,30);
        add(addressLabel);

        addressField = new JTextField();
        addressField.setBounds(400,240,250,30);
        add(addressField);

        JLabel meterLabel = new JLabel("Meter Number");
        meterLabel.setBounds(250,290,120,30);
        add(meterLabel);

        meterField = new JTextField();
        meterField.setBounds(400,290,250,30);
        add(meterField);

        JLabel phoneLabel = new JLabel("Phone Number");
        phoneLabel.setBounds(250,340,120,30);
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(400,340,250,30);
        add(phoneField);

        JButton saveButton = new JButton("Save");
        saveButton.setBounds(400,430,100,40);
        add(saveButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(550,430,100,40);
        add(backButton);

        // Save Customer Details
        saveButton.addActionListener(e -> {

            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String meter = meterField.getText().trim();
            String phone = phoneField.getText().trim();

            if (id.isEmpty() || name.isEmpty() ||
                address.isEmpty() || meter.isEmpty() ||
                phone.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all the fields!");
                return;
            }

            if (Customer.findCustomer(id) != null) {
                JOptionPane.showMessageDialog(this,
                    "Customer ID already exists!");
                return;
            }

            Customer c = new Customer(
                id, name, address, phone, meter
            );

            Customer.addCustomer(c);

            JOptionPane.showMessageDialog(this,
                "Customer Added Successfully!");

            idField.setText("");
            nameField.setText("");
            addressField.setText("");
            meterField.setText("");
            phoneField.setText("");

        });

        backButton.addActionListener(e -> {

            dispose();
            new HomeFrame();

        });

        setVisible(true);
    }
}
