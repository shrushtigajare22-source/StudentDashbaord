import java.awt.*;
import javax.swing.*;

public class StudentDashboard {
    public static void main(String[] args) {
        JFrame f = new JFrame("Student Dashboard");
        f.setSize(450, 480);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout(10, 10));

        
        JPanel header = new JPanel();
        header.setBackground(new Color(41, 98, 255)); // Blue
        header.setPreferredSize(new Dimension(450, 70));
        JLabel title = new JLabel(" STUDENT DASHBOARD");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        f.add(header, BorderLayout.NORTH);

        
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(5, 2, 10, 15));
        center.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        center.setBackground(Color.WHITE);

        center.add(new JLabel("Student Name:"));
        JTextField nameField = new JTextField();
        center.add(nameField);

        center.add(new JLabel("Roll No:"));
        JTextField rollField = new JTextField();
        center.add(rollField);

        center.add(new JLabel("Select Subject:"));
        String[] subjects = {"Java", "Python", "DBMS", "Maths", "C++", "Web Dev"};
        JComboBox<String> subjectBox = new JComboBox<>(subjects);
        center.add(subjectBox);

        center.add(new JLabel("Study Hours Today:"));
        JSlider hoursSlider = new JSlider(0, 8, 2);
        hoursSlider.setMajorTickSpacing(2);
        hoursSlider.setPaintTicks(true);
        hoursSlider.setPaintLabels(true);
        center.add(hoursSlider);

       
        JButton startBtn = new JButton("Start Study 🚀");
        startBtn.setBackground(new Color(0, 200, 83));
        startBtn.setForeground(Color.WHITE);
        startBtn.setFont(new Font("Arial", Font.BOLD, 14));

        JButton clearBtn = new JButton("Clear");
        clearBtn.setBackground(new Color(255, 82, 82));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Arial", Font.BOLD, 14));

        center.add(startBtn);
        center.add(clearBtn);

        f.add(center, BorderLayout.CENTER);

       
        JLabel result = new JLabel("Welcome! Apna Naav Taka ani Start Kara", SwingConstants.CENTER);
        result.setFont(new Font("Arial", Font.BOLD, 14));
        result.setForeground(new Color(55, 55, 55));
        result.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        f.add(result, BorderLayout.SOUTH);

        
        startBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();
            String subject = (String) subjectBox.getSelectedItem();
            int hours = hoursSlider.getValue();

            if (name.isEmpty() || roll.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Naav aani Roll No donhi taka!", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                result.setText("<html><center>Hello " + name + " (Roll: " + roll + ")<br>Subject: " + subject + " | Target: " + hours + " Hours</center></html>");
                JOptionPane.showMessageDialog(f, "All The Best " + name + "!\nAaj " + subject + " che " + hours + " taas study karayche.");
            }
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            rollField.setText("");
            hoursSlider.setValue(2);
            result.setText("Welcome! Apna Naav Taka ani Start Kara");
        });

        f.setLocationRelativeTo(null); // Screen chya madhe yeil
        f.setVisible(true);
    }
}