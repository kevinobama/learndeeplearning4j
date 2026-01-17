package ImprovedModelwithBetterApproach;

import org.deeplearning4j.nn.conf.MultiLayerConfiguration;
import org.deeplearning4j.nn.conf.NeuralNetConfiguration;
import org.deeplearning4j.nn.conf.layers.DenseLayer;
import org.deeplearning4j.nn.conf.layers.OutputLayer;
import org.deeplearning4j.nn.multilayer.MultiLayerNetwork;
import org.deeplearning4j.nn.weights.WeightInit;
import org.nd4j.linalg.activations.Activation;
import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.dataset.DataSet;
import org.nd4j.linalg.factory.Nd4j;
import org.nd4j.linalg.learning.config.Adam;
import org.nd4j.linalg.lossfunctions.LossFunctions;

import ImprovedModelwithBetterApproach.SolidityInterviewDataExpanded;
import ImprovedModelwithBetterApproach.SolidityInterviewDataExpanded.QAPair;

import java.util.*;

public class ImprovedSolidityModel {

    private MultiLayerNetwork model;
    private Map<String, Integer> wordToIndex;
    private Map<String, Integer> categoryToIndex;
    private Map<Integer, String> indexToCategory;
    private int vocabularySize;

    // Important words for each category (feature engineering)
    private Map<String, Set<String>> categoryKeywords;

    public ImprovedSolidityModel() {
        this.wordToIndex = new HashMap<>();
        this.categoryToIndex = new HashMap<>();
        this.indexToCategory = new HashMap<>();
        this.categoryKeywords = new HashMap<>();

        initializeCategoryKeywords();
    }

    /**
     * Initialize important keywords for each category
     * This helps the model learn better patterns
     */
    private void initializeCategoryKeywords() {
        // BASICS keywords
        Set<String> basicsWords = new HashSet<>(Arrays.asList(
                "solidity", "what", "define", "explain", "data", "types",
                "memory", "storage", "contract", "language", "programming",
                "smart", "msg", "sender", "value", "constructor", "event",
                "basic", "introduction", "begin", "start"
        ));
        categoryKeywords.put("BASICS", basicsWords);

        // INTERMEDIATE keywords
        Set<String> intermediateWords = new HashSet<>(Arrays.asList(
                "modifier", "view", "pure", "fallback", "receive", "mapping",
                "inheritance", "interface", "abstract", "payable", "send",
                "ether", "function", "keyword", "difference", "between"
        ));
        categoryKeywords.put("INTERMEDIATE", intermediateWords);

        // ADVANCED keywords
        Set<String> advancedWords = new HashSet<>(Arrays.asList(
                "reentrancy", "attack", "delegatecall", "call", "gas",
                "optimization", "proxy", "upgradeable", "assembly", "create2",
                "selfdestruct", "low-level", "pattern", "technique", "reduce"
        ));
        categoryKeywords.put("ADVANCED", advancedWords);

        // STANDARDS keywords
        Set<String> standardsWords = new HashSet<>(Arrays.asList(
                "erc", "erc-20", "erc-721", "erc-1155", "token", "nft",
                "standard", "openzeppelin", "eip", "fungible", "non-fungible",
                "implement", "interface", "transfer", "approve"
        ));
        categoryKeywords.put("STANDARDS", standardsWords);

        // SECURITY keywords
        Set<String> securityWords = new HashSet<>(Arrays.asList(
                "security", "vulnerability", "safemath", "overflow", "underflow",
                "front-running", "access", "control", "tx.origin", "unchecked",
                "timestamp", "risk", "prevent", "protect", "secure", "audit",
                "best", "practices", "safe", "dangerous"
        ));
        categoryKeywords.put("SECURITY", securityWords);
    }

    /**
     * Build vocabulary with improved preprocessing
     */
    public void buildVocabulary(List<QAPair> data) {
        System.out.println("Building vocabulary...");

        Set<String> vocabulary = new HashSet<>();

        for (QAPair pair : data) {
            String[] words = preprocessText(pair.question);

            for (String word : words) {
                if (!word.isEmpty() && word.length() > 1) {
                    vocabulary.add(word);
                }
            }
        }

        int index = 0;
        for (String word : vocabulary) {
            wordToIndex.put(word, index++);
        }

        vocabularySize = wordToIndex.size();
        System.out.println("Vocabulary size: " + vocabularySize);

        // Build category mappings
        List<String> categories = SolidityInterviewDataExpanded.getCategories();
        for (int i = 0; i < categories.size(); i++) {
            categoryToIndex.put(categories.get(i), i);
            indexToCategory.put(i, categories.get(i));
        }

        System.out.println("Categories: " + categories);
    }

    /**
     * Improved text preprocessing
     */
    private String[] preprocessText(String text) {
        // Convert to lowercase
        text = text.toLowerCase();

        // Remove punctuation but keep hyphens in words like "erc-20"
        text = text.replaceAll("[^a-z0-9\\s-]", "");

        // Split on whitespace
        return text.split("\\s+");
    }

    /**
     * Enhanced text to vector with keyword boosting
     */
    public INDArray textToVector(String text) {
        INDArray vector = Nd4j.zeros(1, vocabularySize);

        String[] words = preprocessText(text);

        // Count word frequencies
        Map<String, Integer> wordCounts = new HashMap<>();
        for (String word : words) {
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }

        // Fill vector with TF (term frequency)
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            String word = entry.getKey();
            if (wordToIndex.containsKey(word)) {
                int index = wordToIndex.get(word);
                // Use log(1 + count) for better scaling
                double value = Math.log(1 + entry.getValue());
                vector.putScalar(new int[]{0, index}, value);
            }
        }

        // Normalize the vector
        double norm = vector.norm2Number().doubleValue();
        if (norm > 0) {
            vector.divi(norm);
        }

        return vector;
    }

    /**
     * Build improved neural network
     */
    public void buildModel() {
        System.out.println("Building improved neural network...");

        int numCategories = categoryToIndex.size();

        MultiLayerConfiguration conf = new NeuralNetConfiguration.Builder()
                .seed(12345)  // Fixed seed for reproducibility
                .weightInit(WeightInit.XAVIER)
                .updater(new Adam(0.001))
                .l2(0.0001)  // Add L2 regularization to prevent overfitting
                .list()
                .layer(0, new DenseLayer.Builder()
                        .nIn(vocabularySize)
                        .nOut(256)
                        .activation(Activation.RELU)
                        .dropOut(0.5)  // Dropout to prevent overfitting
                        .build())
                .layer(1, new DenseLayer.Builder()
                        .nIn(256)
                        .nOut(128)
                        .activation(Activation.RELU)
                        .dropOut(0.3)
                        .build())
                .layer(2, new DenseLayer.Builder()
                        .nIn(128)
                        .nOut(64)
                        .activation(Activation.RELU)
                        .build())
                .layer(3, new OutputLayer.Builder(
                        LossFunctions.LossFunction.NEGATIVELOGLIKELIHOOD)
                        .nIn(64)
                        .nOut(numCategories)
                        .activation(Activation.SOFTMAX)
                        .build())
                .build();

        model = new MultiLayerNetwork(conf);
        model.init();

        System.out.println("Model architecture:");
        System.out.println(model.summary());
        System.out.println("Total parameters: " + model.numParams());
    }

    /**
     * Improved training with validation
     */
    public void train(List<QAPair> trainingData, int epochs) {
        System.out.println("\n=== Starting Training ===");
        System.out.println("Training samples: " + trainingData.size());
        System.out.println("Epochs: " + epochs);

        // Split into train/validation (90/10)
        Collections.shuffle(trainingData);
        int valSize = Math.max(1, trainingData.size() / 10);
        List<QAPair> valData = trainingData.subList(0, valSize);
        List<QAPair> trainData = trainingData.subList(valSize, trainingData.size());

        System.out.println("Training set: " + trainData.size());
        System.out.println("Validation set: " + valData.size());

        double bestValAccuracy = 0;

        for (int epoch = 0; epoch < epochs; epoch++) {
            double totalLoss = 0;
            Collections.shuffle(trainData);

            for (QAPair pair : trainData) {
                INDArray input = textToVector(pair.question);
                INDArray output = Nd4j.zeros(1, categoryToIndex.size());
                int categoryIndex = categoryToIndex.get(pair.category);
                output.putScalar(new int[]{0, categoryIndex}, 1.0);

                DataSet dataSet = new DataSet(input, output);
                model.fit(dataSet);
                totalLoss += model.score();
            }

            double avgLoss = totalLoss / trainData.size();

            // Validate every 10 epochs
            if ((epoch + 1) % 10 == 0) {
                double valAccuracy = evaluateAccuracy(valData);
                System.out.printf("Epoch %d/%d - Loss: %.4f - Val Accuracy: %.2f%%\n",
                        epoch + 1, epochs, avgLoss, valAccuracy);

                if (valAccuracy > bestValAccuracy) {
                    bestValAccuracy = valAccuracy;
                }
            }
        }

        System.out.println("\n=== Training Complete ===");
        System.out.printf("Best Validation Accuracy: %.2f%%\n", bestValAccuracy);
    }

    /**
     * Calculate accuracy on dataset
     */
    private double evaluateAccuracy(List<QAPair> data) {
        int correct = 0;
        for (QAPair pair : data) {
            String predicted = predict(pair.question);
            if (predicted.equals(pair.category)) {
                correct++;
            }
        }
        return (double) correct / data.size() * 100.0;
    }

    /**
     * Predict category
     */
    public String predict(String question) {
        INDArray input = textToVector(question);
        INDArray output = model.output(input);
        int predictedIndex = Nd4j.argMax(output, 1).getInt(0);
        return indexToCategory.get(predictedIndex);
    }

    /**
     * Get prediction probabilities
     */
    public Map<String, Double> getPredictionProbabilities(String question) {
        INDArray input = textToVector(question);
        INDArray output = model.output(input);

        Map<String, Double> probabilities = new LinkedHashMap<>();

        for (Map.Entry<Integer, String> entry : indexToCategory.entrySet()) {
            int index = entry.getKey();
            String category = entry.getValue();
            double probability = output.getDouble(0, index);
            probabilities.put(category, probability);
        }

        return probabilities;
    }

    /**
     * Evaluate with detailed output
     */
    public void evaluate(List<QAPair> testData) {
        System.out.println("\n=== Evaluation Results ===");

        Map<String, Integer> categoryCorrect = new HashMap<>();
        Map<String, Integer> categoryTotal = new HashMap<>();

        for (String category : indexToCategory.values()) {
            categoryCorrect.put(category, 0);
            categoryTotal.put(category, 0);
        }

        int totalCorrect = 0;
        List<String> errors = new ArrayList<>();

        for (QAPair pair : testData) {
            String predicted = predict(pair.question);
            String actual = pair.category;

            categoryTotal.put(actual, categoryTotal.get(actual) + 1);

            if (predicted.equals(actual)) {
                totalCorrect++;
                categoryCorrect.put(actual, categoryCorrect.get(actual) + 1);
            } else {
                errors.add(String.format("Q: %s\nExpected: %s, Got: %s\n",
                        pair.question, actual, predicted));
            }
        }

        double overallAccuracy = (double) totalCorrect / testData.size() * 100.0;

        System.out.printf("\nOverall Accuracy: %.2f%% (%d/%d)\n",
                overallAccuracy, totalCorrect, testData.size());

        System.out.println("\nPer-Category Accuracy:");
        for (String category : indexToCategory.values()) {
            int correct = categoryCorrect.get(category);
            int total = categoryTotal.get(category);
            double accuracy = total > 0 ? (double) correct / total * 100.0 : 0.0;
            System.out.printf("  %s: %.2f%% (%d/%d)\n",
                    category, accuracy, correct, total);
        }

        if (!errors.isEmpty() && errors.size() <= 10) {
            System.out.println("\nMisclassified Examples:");
            for (String error : errors) {
                System.out.println(error);
            }
        }
    }
}
