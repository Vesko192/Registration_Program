package UI;
import javax.swing.*;
import java.awt.*;

public class MainWindow {

    public static void main(String[] args) {

        // Create the main window
        JFrame frame = new JFrame("Course Registration System");

        // Set window dimensions
        frame.setSize(1000, 650);

        // Close application when window closes
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center the window
        frame.setLocationRelativeTo(null);

        // Create main panel
        JPanel panel = new JPanel();

        panel.setLayout(new BorderLayout());

        // Create title
        JLabel title = new JLabel(
            "Course Registration Dashboard"
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));

        title.setHorizontalAlignment(JLabel.CENTER);

        // Create buttons
        JButton coursesButton = new JButton("Course Catalog");

        JButton scheduleButton = new JButton("My Schedule");

        JButton profileButton = new JButton("My Profile");

        // Create navigation panel
        JPanel navigation = new JPanel();

        navigation.add(coursesButton);
        navigation.add(scheduleButton);
        navigation.add(profileButton);

        // Add components to main panel
        panel.add(title, BorderLayout.NORTH);

        panel.add(navigation, BorderLayout.CENTER);

        // Display panel
        frame.add(panel);

        frame.setVisible(true);
    }
}
