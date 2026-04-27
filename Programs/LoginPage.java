import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginPage {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ciera Tech Services");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(670, 500);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        // Main Wrapper
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);

        // --- LEFT PANEL (Space for Images) ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(new EmptyBorder(30, 40, 30, 10));

        // --- 1. Top Image (Benefits) ---
        JPanel topImageSpace = new JPanel(new BorderLayout());
        topImageSpace.setPreferredSize(new Dimension(400, 200));
        topImageSpace.setMaximumSize(new Dimension(400, 200)); // Added to prevent BoxLayout stretching
        topImageSpace.setBackground(Color.WHITE);

        try {
            String path = "drawables/31817.jpg" ;// Make sure this is in your project's root folder
            ImageIcon icon = new ImageIcon(path);
            
            // Check if image loaded correctly
            if (icon.getImageLoadStatus() == MediaTracker.COMPLETE) {
                Image img = icon.getImage().getScaledInstance(400, 200, Image.SCALE_SMOOTH);
                topImageSpace.add(new JLabel(new ImageIcon(img)), BorderLayout.CENTER);
            } else {
                System.out.println("Could not find: " + path);
                topImageSpace.add(new JLabel("File not found: " + path), BorderLayout.CENTER);
                topImageSpace.setBorder(BorderFactory.createDashedBorder(Color.GRAY));
            }
        } catch (Exception e) {
            topImageSpace.add(new JLabel("Error loading image"));
        }

        // --- 2. Oracle Image ---
        JPanel oracleImageSpace = new JPanel(new BorderLayout());
        oracleImageSpace.setPreferredSize(new Dimension(300, 120));
        oracleImageSpace.setMaximumSize(new Dimension(300, 120));
        oracleImageSpace.setBackground(Color.WHITE);

        try {
            String path2 = "drawables/oracle.png"; // Replace with your actual filename
            ImageIcon icon2 = new ImageIcon(path2);
            
            if (icon2.getImageLoadStatus() == MediaTracker.COMPLETE) {
                Image img2 = icon2.getImage().getScaledInstance(300, 120, Image.SCALE_SMOOTH);
                oracleImageSpace.add(new JLabel(new ImageIcon(img2)), BorderLayout.CENTER);
            } else {
                oracleImageSpace.add(new JLabel("Oracle Image Space"), BorderLayout.CENTER);
                oracleImageSpace.setBorder(BorderFactory.createDashedBorder(Color.GRAY));
            }
        } catch (Exception e) {
            oracleImageSpace.add(new JLabel("Error"));
        }

        leftPanel.add(topImageSpace);
        leftPanel.add(Box.createVerticalStrut(40));
        leftPanel.add(oracleImageSpace);
        leftPanel.add(Box.createVerticalGlue());



        // --- RIGHT PANEL (The Login Form) ---
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 10, 8, 10); // Spacing between rows

        // Logo Text Replacement
        JLabel logoTitle = new JLabel("MMLT HSM Portal", SwingConstants.CENTER);
        logoTitle.setFont(new Font("Arial", Font.BOLD, 34));
        logoTitle.setForeground(new Color(12, 54, 120));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        rightPanel.add(logoTitle, gbc);

        JLabel solutionLabel = new JLabel("Ciera Tech Services", SwingConstants.CENTER);
        solutionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridy = 1;
        rightPanel.add(solutionLabel, gbc);

        JLabel slogan = new JLabel("Automate Your WorkFlow", SwingConstants.CENTER);
        slogan.setFont(new Font("Serif", Font.ITALIC, 20));
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 40, 0); // Large gap before fields
        rightPanel.add(slogan, gbc);

        // Form Alignment
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 10, 8, 10);
        
        JTextField societyField = new JTextField("MMLT");
        JTextField yearField = new JTextField("2026");
        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();

        // Society Code
        gbc.gridx = 0; gbc.gridy = 3;
        rightPanel.add(new JLabel("Society Code"), gbc);

        gbc.gridx = 1;
        societyField.setPreferredSize(new Dimension(180, 32));
        societyField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        societyField.setBackground(new Color(230, 255, 255));
        rightPanel.add(societyField, gbc);

        // Year
        gbc.gridx = 0; gbc.gridy = 4;
        rightPanel.add(new JLabel("Year"), gbc);

        gbc.gridx = 1;
        yearField.setPreferredSize(new Dimension(180, 32));
        yearField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        yearField.setBackground(new Color(230, 255, 255));
        rightPanel.add(yearField, gbc);

        // Username
        gbc.gridx = 0; gbc.gridy = 5;
        rightPanel.add(new JLabel("User Name"), gbc);

        gbc.gridx = 1;
        userField.setPreferredSize(new Dimension(180, 32));
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        userField.setBackground(new Color(230, 255, 255));
        rightPanel.add(userField, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 6;
        rightPanel.add(new JLabel("Password"), gbc);

        gbc.gridx = 1;
        passField.setPreferredSize(new Dimension(180, 32));
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        passField.setBackground(new Color(230, 255, 255));
        rightPanel.add(passField, gbc);

        // Buttons Panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnPanel.setBackground(Color.WHITE);
        JButton submitBtn = createFinsysButton("Submit");
        JButton cancelBtn = createFinsysButton("Cancel");
        btnPanel.add(submitBtn);
        btnPanel.add(cancelBtn);

        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 0, 0, 0);
        rightPanel.add(btnPanel, gbc);

        submitBtn.addActionListener(e -> {

            String society = societyField.getText();
            String year = yearField.getText();
            String username = userField.getText();
            String password = new String(passField.getPassword());

            // Validation checks
            if (!ValidationLP.isValidSocietyCode(society)) {
                JOptionPane.showMessageDialog(null, "Invalid Society Code");
                return;
            }

            if (!ValidationLP.isValidYear(year)) {
                JOptionPane.showMessageDialog(null, "Invalid Year");
                return;
            }

            if (!ValidationLP.isValidUsername(username)) {
                JOptionPane.showMessageDialog(null, "Invalid Username");
                return;
            }

            if (!ValidationLP.isValidPassword(password)) {
                JOptionPane.showMessageDialog(null, "Invalid Password");
                return;
            }

            if (username.equals("Prem") && password.equals("1234")) {
                JOptionPane.showMessageDialog(null, "Login Successful ✅");

                // 1. Create the object for your Dashboard page
                DashboardOverview dashboard = new DashboardOverview();

                // 2. Make the Dashboard visible
                dashboard.setVisible(true);

                // 3. Close the current Login window
                // We use SwingUtilities to find the "Window" that holds the button we just clicked
                Window loginWindow = SwingUtilities.getWindowAncestor(submitBtn);
                if (loginWindow != null) {
                    loginWindow.dispose(); // This closes ONLY the login window
                }

            } else {
                JOptionPane.showMessageDialog(null, "Invalid Username or Password ❌");
            }
        });

        // --- BOTTOM STATUS BAR ---
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setBackground(new Color(240, 240, 240));
        bottomBar.setBorder(new EmptyBorder(8, 20, 8, 20));

        JLabel release = new JLabel("Release : 001    Build : 17/05/2025 09:41(am)");
        JLabel support = new JLabel("Support Center No. 9766423202    email : info@cts.com");
        support.setForeground(new Color(220, 100, 0));
        support.setFont(new Font("Segoe UI", Font.BOLD, 12));

        bottomBar.add(release, BorderLayout.WEST);
        bottomBar.add(support, BorderLayout.EAST);

        // Assembly
        JPanel centerContent = new JPanel(new GridLayout(1, 2));
        centerContent.add(leftPanel);
        centerContent.add(rightPanel);
        
        wrapper.add(centerContent, BorderLayout.CENTER);
        wrapper.add(bottomBar, BorderLayout.SOUTH);

        frame.add(wrapper);
        frame.setVisible(true);
    }

    private static JButton createFinsysButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(110, 35));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(225, 225, 225));
        btn.setFocusPainted(false);
        return btn;
    }
}