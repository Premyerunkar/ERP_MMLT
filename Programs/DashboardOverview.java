import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class DashboardOverview extends JFrame {

    public DashboardOverview() {
        setTitle("Ciera Tech Services");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null); // Center window on screen

        // Main background panel with top and left borders to create a white "dashboard area"
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(40, 40, 40, 40)); // Inner padding
        
        // --- Dashboard Header (Text only for now) ---
        GridBagConstraints gbcHeader = new GridBagConstraints();
        gbcHeader.gridx = 0;
        gbcHeader.gridy = 0;
        gbcHeader.gridwidth = GridBagConstraints.REMAINDER; // Span entire width
        gbcHeader.weightx = 1.0;
        gbcHeader.fill = GridBagConstraints.HORIZONTAL;
        gbcHeader.anchor = GridBagConstraints.NORTHWEST;
        gbcHeader.insets = new Insets(0, 0, 30, 0); // Bottom margin
        
        JLabel headerLabel = new JLabel("Dashboard Overview");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        mainPanel.add(headerLabel, gbcHeader);


        // --- Cards Container (Panel to hold the overview cards) ---
        JPanel cardsPanel = new JPanel(new GridLayout(0, 4, 20, 20)); // Grid layout for auto-flowing cards (max 4 per row)
        cardsPanel.setBackground(Color.WHITE);
        
        // Add sample cards. In a real app, this would be a loop based on your data.
        cardsPanel.add(createOverviewCard("L", new Color(255, 105, 180), "Society Details", "Details and overviews")); // (icon, icon color, title, value)
        cardsPanel.add(createOverviewCard("S", new Color(138, 43, 226), "Reciept", "Print Reciept Invoice"));
        cardsPanel.add(createOverviewCard("P", new Color(50, 205, 50), "Payments", "Print Payment Invoice"));
        cardsPanel.add(createOverviewCard("P", new Color(0, 191, 255), "MO", "Member Outstanding details"));
        cardsPanel.add(createOverviewCard("P", new Color(255, 105, 180), "UMS", "User Management System"));
        cardsPanel.add(createOverviewCard("U", new Color(138, 43, 226), "Vendor Info", "Track Vendor Schedules"));
        cardsPanel.add(createOverviewCard("S", new Color(50, 205, 50), "Investment List", "Investment & financial operations"));
        cardsPanel.add(createOverviewCard("I", new Color(0, 191, 255), "Bank Details", "View Banking Details"));
        cardsPanel.add(createOverviewCard("R", new Color(210, 180, 140), "Society Layout", "Society Overview "));

        // Next row
        cardsPanel.add(createOverviewCard("U", new Color(255, 105, 180), "PO", "Track Purchase Orders"));
        cardsPanel.add(createOverviewCard("S", new Color(138, 43, 226), "Sales Quotation", "Overview Sales Quotation"));
        cardsPanel.add(createOverviewCard("I", new Color(50, 205, 50), "Tax Invoice", "Generate Tax Invoices"));
        cardsPanel.add(createOverviewCard("R", new Color(0, 191, 255), "Request Document", "Manage confidential documents"));
        cardsPanel.add(createOverviewCard("U", new Color(255, 105, 180), "Share Capital", "Overview of Share Capital"));
        cardsPanel.add(createOverviewCard("S", new Color(138, 43, 226), "I & J Registry", "Register of showing ownership"));
        cardsPanel.add(createOverviewCard("I", new Color(50, 205, 50), "Outstanding List", "Unpaid dues by members"));
        cardsPanel.add(createOverviewCard("R", new Color(0, 191, 255), "Asset List", "Physical property owned by the society"));

        // Add cardsPanel to mainPanel
        GridBagConstraints gbcCards = new GridBagConstraints();
        gbcCards.gridx = 0;
        gbcCards.gridy = 1;
        gbcCards.weightx = 1.0;
        gbcCards.weighty = 1.0; // Pushes other elements up
        gbcCards.fill = GridBagConstraints.BOTH;
        mainPanel.add(cardsPanel, gbcCards);

        add(mainPanel);
    }

    /**
     * Helper method to create a single overview card panel.
     * This uses a custom layout inside the card itself.
     */
    private JPanel createOverviewCard(String iconChar, Color iconBgColor, String title, String value) {
        GroundedPanel card = new GroundedPanel(15, 2); // 15px radius, 1px border thickness
        card.setBackground(Color.WHITE);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(8, 8, 8, 8)); // Inner padding within the card

        // --- 1. Custom Icon Label (Using colored JLabel) ---
        GridBagConstraints gbcIcon = new GridBagConstraints();
        gbcIcon.gridx = 0;
        gbcIcon.gridy = 0;
        gbcIcon.gridheight = 2; // Span two rows for icon height
        gbcIcon.insets = new Insets(0, 0, 0, 5); // Right margin
        gbcIcon.anchor = GridBagConstraints.CENTER;

        // Custom Jlabel acting as a rounded icon background
        JLabel iconLabel = new JLabel(iconChar) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10); // Rounded icon shape
                g2.dispose();
                super.paintComponent(g);
            }
        };
        iconLabel.setOpaque(false);
        iconLabel.setBackground(iconBgColor);
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setFont(new Font("Monospaced", Font.PLAIN, 10));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconLabel.setPreferredSize(new Dimension(25, 25)); // Set fixed icon size
        card.add(iconLabel, gbcIcon);


        // --- 2. Title Label ---
        GridBagConstraints gbcTitle = new GridBagConstraints();
        gbcTitle.gridx = 1;
        gbcTitle.gridy = 0;
        gbcTitle.anchor = GridBagConstraints.WEST;
        gbcTitle.weightx = 1.0; // Expand to fill width

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(new Color(100, 100, 100)); // Lighter gray text
        card.add(titleLabel, gbcTitle);


        // --- 3. Value Label ---
        GridBagConstraints gbcValue = new GridBagConstraints();
        gbcValue.gridx = 1;
        gbcValue.gridy = 1;
        gbcValue.anchor = GridBagConstraints.WEST;
        gbcValue.insets = new Insets(-5, 0, 0, 0); // Slight negative top inset to align text vertically

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        valueLabel.setForeground(Color.BLACK);
        card.add(valueLabel, gbcValue);

        return card;
    }

    /**
     * A custom JPanel that draws a rounded rectangle with a border/shadow effect.
     */
    class GroundedPanel extends JPanel {
        private int cornerRadius;
        private int strokeThickness;
        private Color borderColor = new Color(230, 230, 230); // Very light gray border

        public GroundedPanel(int radius, int thickness) {
            super();
            this.cornerRadius = radius;
            this.strokeThickness = thickness;
            setOpaque(false); // Important for custom background painting
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Draw Background (Rounded Rectangle)
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth() - strokeThickness, getHeight() - strokeThickness, cornerRadius, cornerRadius);

            // Draw Border/Shadow Effect (Slightly darker line)
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(strokeThickness));
            g2.drawRoundRect(0, 0, getWidth() - strokeThickness, getHeight() - strokeThickness, cornerRadius, cornerRadius);

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardOverview().setVisible(true));
    }
}