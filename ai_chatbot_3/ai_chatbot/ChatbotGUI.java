import java.awt.*;
import javax.swing.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private Chatbot chatbot;

    public ChatbotGUI() {
        chatbot = new Chatbot("faq.txt");

        setTitle("AI Chatbot");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        inputField = new JTextField();
        JButton sendButton = new JButton("Send");

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());
    }

    private void sendMessage() {
        String userInput = inputField.getText();
        if (userInput.isEmpty()) return;

        chatArea.append("You: " + userInput + "\n");

        if (userInput.equalsIgnoreCase("exit")) {
            chatArea.append("Bot: Goodbye!\n");
            System.exit(0);
        }

        String response = chatbot.getResponse(userInput);
        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }
}
