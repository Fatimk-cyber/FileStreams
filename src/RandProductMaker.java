import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;
import java.io.IOException;

public class RandProductMaker extends JFrame {

    private JTextField nameField;
    private JTextField descriptionField;
    private JTextField idField;
    private JTextField costField;
    private JTextField countField;

    private int recordCount = 0;

    private static final String FILE_NAME = "products.dat";

    public RandProductMaker() {

        setTitle("Random Access Product Maker");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(7, 2, 10, 10));

        // Product Name
        add(new JLabel("Product Name:"));
        nameField = new JTextField();
        add(nameField);

        // Description
        add(new JLabel("Description:"));
        descriptionField = new JTextField();
        add(descriptionField);

        // Product ID
        add(new JLabel("Product ID:"));
        idField = new JTextField();
        add(idField);

        // Cost
        add(new JLabel("Cost:"));
        costField = new JTextField();
        add(costField);

        // Record Count
        add(new JLabel("Record Count:"));
        countField = new JTextField("0");
        countField.setEditable(false);
        add(countField);

        // Add Button
        JButton addButton = new JButton("Add Product");
        add(addButton);

        addButton.addActionListener(e -> addProduct());

        // Quit Button
        JButton quitButton = new JButton("Quit");
        add(quitButton);

        quitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void addProduct() {

        // Get information from the form
        String name = nameField.getText().trim();
        String description = descriptionField.getText().trim();
        String ID = idField.getText().trim();
        String costText = costField.getText().trim();

        // Validate required fields
        if (name.isEmpty() || description.isEmpty()
                || ID.isEmpty() || costText.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.");
            return;
        }

        // Validate field lengths
        if (name.length() > Product.NAME_LENGTH
                || description.length() > Product.DESCRIPTION_LENGTH
                || ID.length() > Product.ID_LENGTH) {

            JOptionPane.showMessageDialog(this,
                    "Name must be 35 characters or less,\n"
                            + "Description must be 75 characters or less,\n"
                            + "ID must be 6 characters or less.");
            return;
        }

        try {
            double cost = Double.parseDouble(costText);

            if (!Double.isFinite(cost) || cost < 0) {
                JOptionPane.showMessageDialog(this,
                        "Cost must be a valid non-negative number.");
                return;
            }

            // Create Product object
            Product product = new Product(name, description, ID, cost);

            // Open RandomAccess file
            try (RandomAccessFile file =
                         new RandomAccessFile(FILE_NAME, "rw")) {

                // Move to the end of the file
                file.seek(file.length());

                // Write fixed-length String fields
                file.writeChars(product.getFormattedName());
                file.writeChars(product.getFormattedDescription());
                file.writeChars(product.getFormattedID());

                // Write cost
                file.writeDouble(product.getCost());
            }

            // Update record count
            recordCount++;
            countField.setText(String.valueOf(recordCount));

            // Clear fields
            nameField.setText("");
            descriptionField.setText("");
            idField.setText("");
            costField.setText("");

            JOptionPane.showMessageDialog(this,
                    "Product saved successfully!");

            nameField.requestFocus();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number for cost.");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error saving product: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandProductMaker());
    }

}