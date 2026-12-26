package studentregistration;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/**
 * Login window. Correct credentials open the student dashboard.
 * Demo account -> username: David Hany   password: 2431034
 */
public class LoginFrame extends JFrame {

    private static final Color NAVY = new Color(0x1D, 0x2A, 0x5A);
    private static final Color TEAL = new Color(0x0E, 0x7C, 0x86);

    private final JTextField usernameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);
    private JButton loginButton;

    public LoginFrame() {
        super("Student Registration - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(460, 420);
        setResizable(false);
        setLocationRelativeTo(null);
        setContentPane(buildContent());
        getRootPane().setDefaultButton(loginButton);
        setVisible(true);
    }

    private JPanel buildContent() {
        JPanel root = new JPanel(new BorderLayout());

        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(NAVY);
        banner.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));
        JLabel title = new JLabel("Student Registration", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        JLabel subtitle = new JLabel("David Hany  |  ID: 2431034",
                SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(0xC9, 0xD4, 0xF2));
        banner.add(title, BorderLayout.CENTER);
        banner.add(subtitle, BorderLayout.SOUTH);
        root.add(banner, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(24, 40, 24, 40));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(6, 0, 6, 0);

        c.gridy = 0;
        form.add(new JLabel("Username"), c);
        c.gridy = 1;
        form.add(usernameField, c);
        c.gridy = 2;
        form.add(new JLabel("Password"), c);
        c.gridy = 3;
        form.add(passwordField, c);

        loginButton = new JButton("Login");
        loginButton.setName("loginButton");
        loginButton.setBackground(TEAL);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(e -> tryLogin());

        JButton exitButton = new JButton("Exit");
        exitButton.setFocusPainted(false);
        exitButton.addActionListener(e -> dispose());

        c.gridy = 4;
        c.insets = new Insets(16, 0, 6, 0);
        form.add(loginButton, c);
        c.gridy = 5;
        c.insets = new Insets(6, 0, 6, 0);
        form.add(exitButton, c);

        root.add(form, BorderLayout.CENTER);
        return root;
    }

    private void tryLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.equals("David Hany") && password.equals("2431034")) {
            dispose();
            new StudentDashboard();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Incorrect username or password. Please try again.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            passwordField.requestFocusInWindow();
        }
    }
}