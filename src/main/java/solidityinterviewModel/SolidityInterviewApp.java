package solidityinterviewModel;

import solidityinterviewModel.SolidityInterviewData;
import solidityinterviewModel.SolidityInterviewData.QAPair;
import solidityinterviewModel.SolidityInterviewModel;

import java.util.*;

/**
 * Main application for Solidity Interview Model
 */
public class SolidityInterviewApp {

    public static void main(String[] args) {
        try {
            System.out.println("===========================================");
            System.out.println("   Solidity Interview AI Model - DL4J");
            System.out.println("===========================================\n");

            // Load training data
            List<QAPair> allData = SolidityInterviewData.getTrainingData();
            System.out.println("Total dataset size: " + allData.size());

            // Split data into training (80%) and test (20%)
            Collections.shuffle(allData, new Random(42));
            int trainSize = (int) (allData.size() * 0.8);

            List<QAPair> trainingData = allData.subList(0, trainSize);
            List<QAPair> testData = allData.subList(trainSize, allData.size());

            System.out.println("Training set: " + trainingData.size());
            System.out.println("Test set: " + testData.size());

            // Create and train model
            SolidityInterviewModel model = new SolidityInterviewModel();

            // Build vocabulary from training data
            model.buildVocabulary(trainingData);

            // Build neural network
            model.buildModel();

            // Train the model
            model.train(trainingData, 100);
            System.out.println("\n==================================================================================");
            System.out.println("   evaluate Model ");
            System.out.println("===================================================================================\n");
            // Evaluate on test data
            model.evaluate(testData);

            // Interactive prediction
            System.out.println("\n==================================================================================");
            System.out.println("   Interactive Question Categorization");
            System.out.println("===================================================================================n");

            String[] testQuestions = {
                    "What is Solidity?",
                    "How do you prevent reentrancy attacks?",
                    "What is ERC-20 token standard?",
                    "Explain the difference between call and delegatecall",
                    "What are modifiers in Solidity?"
            };

            for (String question : testQuestions) {
                System.out.println("\nQuestion: " + question);
                String category = model.predict(question);
                System.out.println("Predicted Category: " + category);

                // Show probabilities
                Map<String, Double> probabilities =
                        model.getPredictionProbabilities(question);

                System.out.println("Confidence scores:");
                probabilities.entrySet().stream()
                        .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                        .forEach(entry ->
                                System.out.printf("  %s: %.2f%%\n",
                                        entry.getKey(), entry.getValue() * 100));
            }

            // Save model
            //model.saveModel("solidity_interview_model.zip");

            System.out.println("\n===========================================");
            System.out.println("   Training Complete!");
            System.out.println("===========================================");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}