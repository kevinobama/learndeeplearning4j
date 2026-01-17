package ImprovedModelwithBetterApproach;

import ImprovedModelwithBetterApproach.SolidityInterviewDataExpanded;
import ImprovedModelwithBetterApproach.SolidityInterviewDataExpanded.QAPair;
import ImprovedModelwithBetterApproach.ImprovedSolidityModel;
import java.util.*;

public class ImprovedSolidityApp {

    public static void main(String[] args) {
        try {
            System.out.println("===========================================");
            System.out.println("   Improved Solidity Interview AI Model");
            System.out.println("===========================================\n");

            // Load expanded training data
            List<QAPair> allData = SolidityInterviewDataExpanded.getTrainingData();
            System.out.println("Total dataset size: " + allData.size());

            // Split data: 80% train, 20% test
            Collections.shuffle(allData, new Random(42));
            int trainSize = (int) (allData.size() * 0.8);

            List<QAPair> trainingData = allData.subList(0, trainSize);
            List<QAPair> testData = allData.subList(trainSize, allData.size());

            System.out.println("Training set: " + trainingData.size());
            System.out.println("Test set: " + testData.size());

            // Create and train improved model
            ImprovedSolidityModel model = new ImprovedSolidityModel();

            model.buildVocabulary(trainingData);
            model.buildModel();
            model.train(trainingData, 200);  // More epochs for better learning

            // Evaluate
            model.evaluate(testData);

            // Test predictions
            System.out.println("\n===========================================");
            System.out.println("   Test Predictions");
            System.out.println("===========================================\n");

            String[] testQuestions = {
                    "What is Solidity?",
                    "What is Solidity used for?",
                    "Explain Solidity programming language",
                    "How to prevent reentrancy attacks?",
                    "What is delegatecall?",
                    "What is ERC-20 token standard?",
                    "Explain ERC-721 NFT",
                    "What are modifiers in Solidity?",
                    "What is SafeMath library?",
                    "Explain gas optimization"
            };

            for (String question : testQuestions) {
                System.out.println("Question: " + question);
                String category = model.predict(question);
                System.out.println("Predicted: " + category);

                Map<String, Double> probs = model.getPredictionProbabilities(question);
                System.out.println("Confidence:");
                probs.entrySet().stream()
                        .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                        .limit(3)
                        .forEach(e -> System.out.printf("  %s: %.2f%%\n",
                                e.getKey(), e.getValue() * 100));
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}