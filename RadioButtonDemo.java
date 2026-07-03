import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * RadioButtonDemo
 * Assignment 2 - Java Swing application
 * Uses five JRadioButtons to let the user choose which kind of pet
 * is displayed. The chosen pet's picture is shown, and the selection
 * is also confirmed to the user in a message box.
 */
public class RadioButtonDemo extends JFrame implements ActionListener {

    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private ButtonGroup petGroup;
    private JLabel imageLabel;

    // Change these file names to match images you place in the same folder
    // as this program (e.g. bird.png, cat.png, dog.png, rabbit.png, pig.png)
    private static final String BIRD_IMG   = "bird.png";
    private static final String CAT_IMG    = "cat.png";
    private static final String DOG_IMG    = "dog.png";
    private static final String RABBIT_IMG = "rabbit.png";
    private static final String PIG_IMG    = "pig.png";

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ---- Left panel: radio buttons ----
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new GridLayout(5, 1, 5, 5));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        birdButton   = new JRadioButton("Bird");
        catButton    = new JRadioButton("Cat");
        dogButton    = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton    = new JRadioButton("Pig");

        // Group the buttons so only one can be selected at a time
        petGroup = new ButtonGroup();
        petGroup.add(birdButton);
        petGroup.add(catButton);
        petGroup.add(dogButton);
        petGroup.add(rabbitButton);
        petGroup.add(pigButton);

        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);

        // Register listeners
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        // ---- Right panel: image display ----
        imageLabel = new JLabel("Select a pet", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(300, 250));
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        add(radioPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        // Default selection, matching the sample screenshot (Pig selected)
        pigButton.setSelected(true);
        updateImage("Pig", PIG_IMG);

        pack();
        setSize(500, 300);
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String petName;
        String fileName;

        if (e.getSource() == birdButton) {
            petName = "Bird";
            fileName = BIRD_IMG;
        } else if (e.getSource() == catButton) {
            petName = "Cat";
            fileName = CAT_IMG;
        } else if (e.getSource() == dogButton) {
            petName = "Dog";
            fileName = DOG_IMG;
        } else if (e.getSource() == rabbitButton) {
            petName = "Rabbit";
            fileName = RABBIT_IMG;
        } else {
            petName = "Pig";
            fileName = PIG_IMG;
        }

        updateImage(petName, fileName);

        // Show the selection in a message box, as required by the assignment
        JOptionPane.showMessageDialog(
                this,
                "You selected: " + petName,
                "Pet Selection",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * Updates the image label with the picture for the chosen pet.
     * If the image file cannot be found, a text placeholder is shown
     * instead so the program still runs without external images.
     */
    private void updateImage(String petName, String fileName) {
        ImageIcon icon = new ImageIcon(fileName);
        if (icon.getIconWidth() > 0) {
            Image scaled = icon.getImage().getScaledInstance(280, 220, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText(null);
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText(petName + " (image not found: " + fileName + ")");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RadioButtonDemo frame = new RadioButtonDemo();
            frame.setVisible(true);
        });
    }
}
