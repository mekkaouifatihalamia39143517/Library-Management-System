import javax.swing.*;
import java.awt.*;

public class BorrowBookFrame extends JFrame {

    public BorrowBookFrame() {
        setTitle("Borrow Book");
        setSize(400, 250);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField title = new JTextField();
        JTextField name = new JTextField();
        JButton btn = new JButton("Validate");

        panel.add(new JLabel("Book Title:"));
        panel.add(title);
        panel.add(new JLabel("Borrower Name:"));
        panel.add(name);
        panel.add(new JLabel(""));
        panel.add(btn);

        add(panel);

        btn.addActionListener(e -> {
            if (title.getText().isEmpty() || name.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields");
            } else {
                Book b = Library.searchBook(title.getText());
                if (b == null) {
                    JOptionPane.showMessageDialog(this, "Book not found");
                } else if (b.isBorrowed()) {
                    JOptionPane.showMessageDialog(this, "Book already borrowed");
                } else {
                    b.setBorrowed(true);
                    JOptionPane.showMessageDialog(this, "Book borrowed successfully by " + name.getText());
                    dispose();
                }
            }
        });

        setVisible(true);
    }
}
