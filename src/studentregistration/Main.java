package studentregistration;

import javax.swing.SwingUtilities;

/**
 * Entry point of the Student Registration application.
 *
 * Student: David Hany
 * ID:      2431034
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}