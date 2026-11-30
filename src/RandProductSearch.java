import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;
import java.io.IOException;

public class RandProductSearch extends JFrame {

    private JTextField searchField;
    private JTextArea resultsArea;

    private static final String FILE_NAME = "products.dat";

    private static final int RECORD_SIZE = 240;

    public RandProductSearch() {

        setTitle("Random Access Product Search");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout());

        searchPanel.add(new JLabel("Enter Product Name:"));

        searchField = new JTextField(20);
        searchPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        searchPanel.add(searchButton);

        JButton quitButton = new JButton("Quit");
        searchPanel.add(quitButton);

        add(searchPanel, BorderLayout.NORTH);

        // Results area
        resultsArea = new JTextArea();
        resultsArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultsArea);
        add(scrollPane, BorderLayout.CENTER);

        // Button actions
        searchButton.addActionListener(e -> searchProducts());

        searchField.addActionListener(e -> searchProducts());

        quitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private String readFixedString(RandomAccessFile file, int length)
            throws IOException {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < length; i++) {
            result.append(file.readChar());
        }

        return result.toString().trim();
    }

    private void searchProducts() {

        String searchName = searchField.getText().trim();

        if (searchName.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a product name to search.");
            return;
        }

        resultsArea.setText("");

        int matches = 0;

        try (RandomAccessFile file =
                     new RandomAccessFile(FILE_NAME, "r")) {

            if (file.length() % RECORD_SIZE != 0) {
                resultsArea.setText("The product file has an invalid size.");
                return;
            }

            while (file.getFilePointer() < file.length()) {

                String name = readFixedString(file, 35);
                String description = readFixedString(file, 75);
                String ID = readFixedString(file, 6);
                double cost = file.readDouble();

                if (name.toLowerCase().contains(
                        searchName.toLowerCase())) {

                    matches++;

                    resultsArea.append(
                            "Product Name: " + name + "\n"
                                    + "Description: " + description + "\n"
                                    + "Product ID: " + ID + "\n"
                                    + "Cost: $" + String.format("%.2f", cost)
                                    + "\n"
                                    + "-----------------------------\n"
                    );
                }
            }

            if (matches == 0) {
                resultsArea.setText("No matching products found.");
            } else {
                resultsArea.append("\nTotal matches found: " + matches);
            }

        } catch (IOException e) {
            resultsArea.setText(
                    "Error reading products.dat: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new RandProductSearch());

    }

}