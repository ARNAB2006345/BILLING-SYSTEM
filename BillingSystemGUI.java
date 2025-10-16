import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.sql.Timestamp; // For Phase 2

public class BillingSystemGUI extends JFrame implements ActionListener {

    // 💰 Define Product Prices
    private final Map<String, Double> prices = new HashMap<>();
    private JCheckBox laptop, phone, tablet;
    private JLabel totalLabel;
    private JButton calculateButton, saveButton; // saveButton for Phase 2

    // 🔨 Database Handler (Placeholder for Phase 2)
    private final DatabaseHandler dbHandler = new DatabaseHandler();

    /**
     * Constructor to set up the GUI components.
     */
    public BillingSystemGUI() {
        super("Electronic Billing System"); // Window Title

        // 1. Initialize Prices
        prices.put("Laptop", 75000.00);
        prices.put("Phone", 25000.00);
        prices.put("Tablet", 15000.00);

        // 2. Initialize Components
        laptop = new JCheckBox("Laptop - ₹" + prices.get("Laptop"));
        phone = new JCheckBox("Phone - ₹" + prices.get("Phone"));
        tablet = new JCheckBox("Tablet - ₹" + prices.get("Tablet"));

        totalLabel = new JLabel("Total Bill: ₹0.00");
        calculateButton = new JButton("Calculate Total");
        saveButton = new JButton("Save Bill (JDBC)"); // For Phase 2

        // 3. Set Layout and Add Components
        setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10)); // Simple FlowLayout

        // Add Product Checkboxes
        add(new JLabel("--- Select Items ---"));
        add(laptop);
        add(phone);
        add(tablet);

        // Add Actions
        add(calculateButton);
        add(saveButton);
        add(new JLabel("------------------"));
        add(totalLabel);

        // 4. Register Event Listeners
        calculateButton.addActionListener(this);
        saveButton.addActionListener(this);

        // 5. JFrame Configuration
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    /**
     * Main event handler for buttons.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calculateButton) {
            calculateTotal();
        } else if (e.getSource() == saveButton) {
            saveBill();
        }
    }

    /**
     * Calculates the total amount based on selected items.
     */
    private double calculateTotal() {
        double total = 0.0;
        String billDetails = "";

        if (laptop.isSelected()) {
            total += prices.get("Laptop");
            billDetails += "Laptop, ";
        }
        if (phone.isSelected()) {
            total += prices.get("Phone");
            billDetails += "Phone, ";
        }
        if (tablet.isSelected()) {
            total += prices.get("Tablet");
            billDetails += "Tablet, ";
        }

        // Update the GUI label
        totalLabel.setText(String.format("Total Bill: ₹%.2f", total));
        
        // Return total for use in saveBill()
        return total;
    }

    /**
     * (Phase 2) Saves the bill details to the database.
     */
    private void saveBill() {
        double total = calculateTotal(); // Recalculate or use the current value
        
        // Get the list of selected items
        String items = "";
        if (laptop.isSelected()) items += "Laptop ";
        if (phone.isSelected()) items += "Phone ";
        if (tablet.isSelected()) items += "Tablet ";
        
        if (total > 0) {
            boolean success = dbHandler.saveTransaction(items.trim(), total);
            if (success) {
                JOptionPane.showMessageDialog(this, "Bill saved successfully! Items: " + items.trim(), "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save bill to database.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select items before saving the bill.", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Use the event-dispatching thread for GUI updates
        SwingUtilities.invokeLater(() -> new BillingSystemGUI());
    }
}