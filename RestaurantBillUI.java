import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class MenuItem {
    private String itemName;
    private double price;

    public MenuItem(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }
}

class Bill {
    private int billNumber;
    private String date;
    private Map<String, Integer> order;
    private double totalPayable;

    public Bill(int billNumber, String date, Map<String, Integer> order, double totalPayable) {
        this.billNumber = billNumber;
        this.date = date;
        this.order = order;
        this.totalPayable = totalPayable;
    }

    @Override
    public String toString() {
        StringBuilder billDetails = new StringBuilder("Bill Number: " + billNumber + "\nDate: " + date + "\nOrder:\n");
        for (Map.Entry<String, Integer> entry : order.entrySet()) {
            billDetails.append(entry.getKey()).append(" x ").append(entry.getValue()).append("\n");
        }
        billDetails.append("Total Payable: ₹").append(totalPayable).append("\n");
        return billDetails.toString();
    }
}

public class RestaurantBillUI {
    public static void main(String[] args) {
        // Menu items
        MenuItem[] menu = {
            new MenuItem("Idli", 60),
            new MenuItem("Dosa", 80),
            new MenuItem("Vada", 30),
            new MenuItem("Upma", 45),
            new MenuItem("Payasam", 70),
            new MenuItem("Pongal", 80),
            new MenuItem("Filter Coffee", 35),
            new MenuItem("Tea", 30),
            new MenuItem("Buttermilk", 20),
            new MenuItem("Coconut Water", 25)
        };

        // Frame setup
        JFrame frame = new JFrame("Restaurant Bill");
        frame.setSize(450, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Components
        JLabel billNumberLabel = new JLabel("Bill Number:");
        billNumberLabel.setBounds(10, 10, 100, 25);
        JTextField billNumberField = new JTextField();
        billNumberField.setBounds(120, 10, 150, 25);

        JLabel dateLabel = new JLabel("Date (yyyy-mm-dd):");
        dateLabel.setBounds(10, 45, 150, 25);
        JTextField dateField = new JTextField();
        dateField.setBounds(120, 45, 150, 25);

        JLabel itemLabel = new JLabel("Item Name:");
        itemLabel.setBounds(10, 80, 100, 25);
        JTextField itemField = new JTextField();
        itemField.setBounds(120, 80, 150, 25);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(10, 115, 100, 25);
        JTextField quantityField = new JTextField();
        quantityField.setBounds(120, 115, 50, 25);

        JButton addButton = new JButton("Add Item");
        addButton.setBounds(10, 150, 260, 25);

        JButton generateBillButton = new JButton("Generate Bill");
        generateBillButton.setBounds(10, 185, 260, 25);

        JTextArea billArea = new JTextArea();
        billArea.setBounds(10, 220, 400, 250);
        billArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(billArea);
        scrollPane.setBounds(10, 220, 400, 250);

        // To store the order items
        Map<String, Integer> order = new HashMap<>();

        frame.add(billNumberLabel);
        frame.add(billNumberField);
        frame.add(dateLabel);
        frame.add(dateField);
        frame.add(itemLabel);
        frame.add(itemField);
        frame.add(quantityLabel);
        frame.add(quantityField);
        frame.add(addButton);
        frame.add(generateBillButton);
        frame.add(scrollPane);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Get input data
                String itemName = itemField.getText().trim();
                int quantity = Integer.parseInt(quantityField.getText());

                // Find menu item
                MenuItem selectedItem = null;
                for (MenuItem item : menu) {
                    if (item.getItemName().equalsIgnoreCase(itemName)) {
                        selectedItem = item;
                        break;
                    }
                }

                if (selectedItem == null) {
                    JOptionPane.showMessageDialog(frame, "Item not found in menu.");
                    return;
                }

                // Update order
                order.put(itemName, order.getOrDefault(itemName, 0) + quantity);

                // Clear input fields for the next item
                itemField.setText("");
                quantityField.setText("");

                // Display current order
                StringBuilder orderDetails = new StringBuilder("Current Order:\n");
                for (Map.Entry<String, Integer> entry : order.entrySet()) {
                    orderDetails.append(entry.getKey()).append(" x ").append(entry.getValue()).append("\n");
                }
                billArea.setText(orderDetails.toString());
            }
        });

        generateBillButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Get input data
                int billNumber = Integer.parseInt(billNumberField.getText());
                String date = dateField.getText();

                // Calculate total payable
                double subTotal = 0;
                for (Map.Entry<String, Integer> entry : order.entrySet()) {
                    String orderedItem = entry.getKey();
                    int quantity = entry.getValue();
                    for (MenuItem menuItem : menu) {
                        if (menuItem.getItemName().equalsIgnoreCase(orderedItem)) {
                            subTotal += menuItem.getPrice() * quantity;
                            break;
                        }
                    }
                }

                double discount = subTotal * 0.05; // 5% discount
                double serviceCharge = subTotal * 0.025; // 2.5% service charge
                double sgst = subTotal * 0.09; // 9% SGST
                double cgst = subTotal * 0.09; // 9% CGST

                double totalPayable = subTotal - discount + serviceCharge + sgst + cgst;

                // Create and display the bill
                Bill bill = new Bill(billNumber, date, order, totalPayable);
                billArea.setText(bill.toString());
            }
        });

        frame.setVisible(true);
    }
}
