import java.util.*;

public class Chatbot {

    private Map<String, String> responses;

    public Chatbot(String faqFile) {
        responses = FAQTrainer.loadFAQ(faqFile);
    }

    public String getResponse(String input) {

        input = NLPProcessor.preprocess(input);

        String bestMatch = null;
        int highestScore = 0;

        for (String key : responses.keySet()) {
            int score = similarityScore(input, key);
            if (score > highestScore) {
                highestScore = score;
                bestMatch = key;
            }
        }

        if (bestMatch != null && highestScore > 0) {
            return responses.get(bestMatch);
        } else {
            return "Sorry, I don't understand your question.";
        }
    }

    private int similarityScore(String input, String key) {
        String[] inputWords = input.split(" ");
        String[] keyWords = key.split(" ");

        int score = 0;

        for (String word1 : inputWords) {
            for (String word2 : keyWords) {
                if (word1.equals(word2)) {
                    score++;
                }
            }
        }

        return score;
    }
}
