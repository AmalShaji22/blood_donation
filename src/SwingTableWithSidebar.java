import javax.swing.*;
import java.awt.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SwingTableWithSidebar {

    public static void main(String[] args) {
        // Create main frame
        JFrame frame = new JFrame("Swing UI with Table and Sidebar");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        // Main panel using BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());

        // ==== LEFT PANEL (Buttons) ====
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30)); // Padding

        buttonPanel.add(Box.createVerticalGlue()); // Push buttons to center

        for (int i = 1; i <= 4; i++) {
            JButton button = new JButton("Button " + i);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            buttonPanel.add(button);
            buttonPanel.add(Box.createVerticalStrut(10));
        }

        buttonPanel.remove(buttonPanel.getComponentCount() - 1); // Remove last strut
        buttonPanel.add(Box.createVerticalGlue()); // Push from bottom

        mainPanel.add(buttonPanel, BorderLayout.WEST);

        // ==== TOP PANEL (Heading) ====
        JLabel headingLabel = new JLabel("Table Heading", SwingConstants.CENTER);
        headingLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headingLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding

        mainPanel.add(headingLabel, BorderLayout.NORTH);

        // ==== CENTER PANEL (Table) ====
        String[] columnNames = { "ID", "Name", "Age" };
        Object[][] data = {
                { 1, "Alice", 30 },
                { 2, "Bob", 25 },
                { 3, "Charlie", 35 },
                { 4, "Diana", 28 }
        };

        JTable table = new JTable(new DefaultTableModel(data, columnNames));
        JScrollPane tableScrollPane = new JScrollPane(table);

        mainPanel.add(tableScrollPane, BorderLayout.CENTER);

        // Add main panel to frame
        frame.add(mainPanel);
        frame.setVisible(true);
    }
}

