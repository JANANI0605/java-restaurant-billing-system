import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;


class Customer {
    private String name;
    private String contact;
    private double billAmount;

    public Customer(String name, String contact) {
        this.name = name;
        this.contact = contact;
        this.billAmount = 0.0;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public double getBillAmount() {
        return billAmount;
    }

    public void setBillAmount(double billAmount) {
        this.billAmount = billAmount;
    }
}

class MenuItem {
    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return name + " - Rs" + price;
    }
}

class Bill {
    private List<String> items = new ArrayList<>();
    private double subtotal = 0.0;
    private double cgst = 0.0;
    private double sgst = 0.0;
    private double total = 0.0;

    public void addItem(String itemName, int quantity, double price) {
        items.add(itemName + " x" + quantity + " - Rs" + (quantity * price));
        subtotal += quantity * price;
    }

    public void calculateTaxes() {
        cgst = subtotal * 0.09;
        sgst = subtotal * 0.09;
        total = subtotal + cgst + sgst;
    }

    public double getTotal() {
        return total;
    }

    public String toString() {
        StringBuilder billDetails = new StringBuilder("Bill Details:\n");
        for (String item : items) {
            billDetails.append(item).append("\n");
        }
        billDetails.append("\nSubtotal: Rs").append(String.format("%.2f", subtotal));
        billDetails.append("\nCGST (9%): Rs").append(String.format("%.2f", cgst));
        billDetails.append("\nSGST (9%): Rs").append(String.format("%.2f", sgst));
        billDetails.append("\nTotal Payable: Rs").append(String.format("%.2f", total));
        return billDetails.toString();
    }
}

interface FileOperations {
    void writeMenuToFile(String filename, List<MenuItem> menu) throws IOException;

    List<MenuItem> readMenuFromFile(String filename) throws IOException;
}

class MenuFileHandler implements FileOperations {
    public void writeMenuToFile(String filename, List<MenuItem> menu) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (MenuItem item : menu) {
                writer.write(item.getName() + "," + item.getPrice());
                writer.newLine();
            }
        }
    }

    public List<MenuItem> readMenuFromFile(String filename) throws IOException {
        List<MenuItem> menu = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                menu.add(new MenuItem(parts[0], Double.parseDouble(parts[1])));
            }
        }
        return menu;
    }
}

public class RestaurantManagementApp {
    private static List<MenuItem> menu = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static MenuFileHandler fileHandler = new MenuFileHandler();
    private static final String MENU_FILE = "menu.txt";

    public static void main(String[] args) {
        try {
            menu = fileHandler.readMenuFromFile(MENU_FILE);
        } catch (IOException e) {
            System.out.println("Error loading menu: " + e.getMessage());
        }

        JFrame frame = new JFrame("Restaurant Management System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        JButton viewMenuButton = new JButton("View Menu");
        JButton addCustomerButton = new JButton("Add Customer");
        JButton createBillButton = new JButton("Create Bill");
        JButton viewCustomersButton = new JButton("View Customers");

        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(viewMenuButton);
        panel.add(addCustomerButton);
        panel.add(createBillButton);
        panel.add(viewCustomersButton);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        viewMenuButton.addActionListener(e -> {
            displayArea.setText("Menu:\n");
            for (int i = 0; i < menu.size(); i++) {
                displayArea.append((i + 1) + ". " + menu.get(i) + "\n");
            }
        });

        addCustomerButton.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(frame, "Enter customer name:");
            String contact = JOptionPane.showInputDialog(frame, "Enter customer contact:");
            if (name != null && contact != null) {
                customers.add(new Customer(name, contact));
                displayArea.setText("Customer added: " + name + "\n");
            }
        });

        createBillButton.addActionListener(e -> {
            if (customers.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No customers available. Please add a customer first.");
                return;
            }

            String customerName = JOptionPane.showInputDialog(frame, "Enter customer name for billing:");
            Customer customer = customers.stream()
                    .filter(c -> c.getName().equalsIgnoreCase(customerName))
                    .findFirst()
                    .orElse(null);

            if (customer == null) {
                JOptionPane.showMessageDialog(frame, "Customer not found. Please try again.");
                return;
            }

            Bill bill = new Bill();
            boolean ordering = true;

            while (ordering) {
                StringBuilder menuDisplay = new StringBuilder("Menu:\n");
                for (int i = 0; i < menu.size(); i++) {
                    menuDisplay.append((i + 1)).append(". ").append(menu.get(i)).append("\n");
                }
                menuDisplay.append("\nEnter menu item number (or type 'done' to finish):");

                String menuOption = JOptionPane.showInputDialog(frame, menuDisplay.toString());
                if (menuOption == null || menuOption.equalsIgnoreCase("done")) {
                    ordering = false;
                    continue;
                }

                try {
                    int itemIndex = Integer.parseInt(menuOption) - 1;
                    if (itemIndex < 0 || itemIndex >= menu.size()) {
                        JOptionPane.showMessageDialog(frame, "Invalid item number. Try again.");
                        continue;
                    }

                    String quantityStr = JOptionPane.showInputDialog(frame, "Enter quantity for " + menu.get(itemIndex).getName() + ":");
                    if (quantityStr == null) {
                        continue;
                    }

                    int quantity = Integer.parseInt(quantityStr);
                    if (quantity <= 0) {
                        JOptionPane.showMessageDialog(frame, "Quantity must be positive. Try again.");
                        continue;
                    }

                    bill.addItem(menu.get(itemIndex).getName(), quantity, menu.get(itemIndex).getPrice());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input. Please enter numbers only.");
                }
            }

            bill.calculateTaxes();
            customer.setBillAmount(bill.getTotal());
            displayArea.setText(bill.toString());
        });

        viewCustomersButton.addActionListener(e -> {
            displayArea.setText("Customers:\n");
            for (Customer customer : customers) {
                displayArea.append("Name: " + customer.getName() + ", Contact: " + customer.getContact() + ", Bill Amount: Rs" + String.format("%.2f", customer.getBillAmount()) + "\n");
            }
        });

        frame.setVisible(true);
    }
}
