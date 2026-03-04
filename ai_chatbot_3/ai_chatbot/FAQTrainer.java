import java.io.*;
import java.util.*;

public class FAQTrainer {

    public static Map<String, String> loadFAQ(String filePath) {
        Map<String, String> faqMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 2) {
                    faqMap.put(parts[0].trim(), parts[1].trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading FAQ file.");
        }

        return faqMap;
    }
}
