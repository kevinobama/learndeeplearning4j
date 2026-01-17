package solidityinterviewModel;

import org.deeplearning4j.nn.conf.MultiLayerConfiguration;
import org.deeplearning4j.nn.conf.NeuralNetConfiguration;
import org.deeplearning4j.nn.conf.layers.DenseLayer;
import org.deeplearning4j.nn.conf.layers.OutputLayer;
import org.deeplearning4j.nn.multilayer.MultiLayerNetwork;
import org.deeplearning4j.nn.weights.WeightInit;
import org.nd4j.linalg.activations.Activation;
import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.dataset.DataSet;
import org.nd4j.linalg.dataset.api.iterator.DataSetIterator;
import org.nd4j.linalg.factory.Nd4j;
import org.nd4j.linalg.learning.config.Adam;
import org.nd4j.linalg.lossfunctions.LossFunctions;
import solidityinterviewModel.SolidityInterviewData;
import solidityinterviewModel.SolidityInterviewData.QAPair;
import java.util.*;

/**
 * Simple Neural Network for Solidity Interview Question Classification
 */
public class SolidityInterviewModel {

    private MultiLayerNetwork model;
    private Map<String, Integer> wordToIndex;
    private Map<String, Integer> categoryToIndex;
    private Map<Integer, String> indexToCategory;
    private int vocabularySize;
    private int maxSequenceLength = 50;

    public SolidityInterviewModel() {
        this.wordToIndex = new HashMap<>();
        this.categoryToIndex = new HashMap<>();
        this.indexToCategory = new HashMap<>();
    }

    /**
     * Build vocabulary from training data
     */
    public void buildVocabulary(List<QAPair> data) {
        System.out.println("Building vocabulary...");

        Set<String> vocabulary = new HashSet<>();

        // Extract all unique words
        for (QAPair pair : data) {
            String[] words = pair.question.toLowerCase()
                    .replaceAll("[^a-zA-Z0-9 ]", "")
                    .split("\\s+");

            for (String word : words) {
                if (!word.isEmpty()) {
                    vocabulary.add(word);
                }
            }
        }

        // Build word-to-index mapping
        int index = 0;
        for (String word : vocabulary) {
            wordToIndex.put(word, index++);
        }

        vocabularySize = wordToIndex.size();
        System.out.println("Vocabulary size: " + vocabularySize);

        // Build category mappings
        List<String> categories = SolidityInterviewData.getCategories();
        for (int i = 0; i < categories.size(); i++) {
            categoryToIndex.put(categories.get(i), i);
            indexToCategory.put(i, categories.get(i));
        }

        System.out.println("Categories: " + categories.size());
    }

    /**
     * Convert text to vector representation (Bag of Words)
     */
    public INDArray textToVector(String text) {
        INDArray vector = Nd4j.zeros(1, vocabularySize);

        String[] words = text.toLowerCase()
                .replaceAll("[^a-zA-Z0-9 ]", "")
                .split("\\s+");

        for (String word : words) {
            if (wordToIndex.containsKey(word)) {
                int index = wordToIndex.get(word);
                vector.putScalar(new int[]{0, index}, 1.0);
            }
        }

        return vector;
    }

    /**
     * Create neural network configuration
     */
    public void buildModel() {
        System.out.println("Building neural network...");

        int numCategories = categoryToIndex.size();

        MultiLayerConfiguration conf = new NeuralNetConfiguration.Builder()
                .seed(123)
                .weightInit(WeightInit.XAVIER)
                .updater(new Adam(0.001))
                .list()
                .layer(0, new DenseLayer.Builder()
                        .nIn(vocabularySize)
                        .nOut(128)
                        .activation(Activation.RELU)
                        .build())
                .layer(1, new DenseLayer.Builder()
                        .nIn(128)
                        .nOut(64)
                        .activation(Activation.RELU)
                        .build())
                .layer(2, new OutputLayer.Builder(
                        LossFunctions.LossFunction.NEGATIVELOGLIKELIHOOD)
                        .nIn(64)
                        .nOut(numCategories)
                        .activation(Activation.SOFTMAX)
                        .build())
                .build();

        model = new MultiLayerNetwork(conf);
        model.init();

        System.out.println("Model built successfully!");
        System.out.println("Parameters: " + model.numParams());
    }

    /**
     * Train the model
     */
    public void train(List<QAPair> trainingData, int epochs) {
        System.out.println("\nStarting training...");
        System.out.println("Training samples: " + trainingData.size());
        System.out.println("Epochs: " + epochs);

        for (int epoch = 0; epoch < epochs; epoch++) {
            double totalLoss = 0;

            // Shuffle training data
            Collections.shuffle(trainingData);

            for (QAPair pair : trainingData) {
                // Convert question to vector
                INDArray input = textToVector(pair.question);

                // Create one-hot encoded output
                INDArray output = Nd4j.zeros(1, categoryToIndex.size());
                int categoryIndex = categoryToIndex.get(pair.category);
                output.putScalar(new int[]{0, categoryIndex}, 1.0);

                // Create dataset
                DataSet dataSet = new DataSet(input, output);

                // Train on this sample
                model.fit(dataSet);

                // Calculate loss
                totalLoss += model.score();
            }

            double avgLoss = totalLoss / trainingData.size();

            if ((epoch + 1) % 10 == 0) {
                System.out.printf("Epoch %d/%d - Loss: %.4f\n",
                        epoch + 1, epochs, avgLoss);
            }
        }

        System.out.println("\nTraining completed!");
    }

    /**
     * Predict category for a question
     */
    public String predict(String question) {
        INDArray input = textToVector(question);
        INDArray output = model.output(input);

        int predictedIndex = Nd4j.argMax(output, 1).getInt(0);
        return indexToCategory.get(predictedIndex);
    }

    /**
     * Get prediction probabilities for all categories
     */
    public Map<String, Double> getPredictionProbabilities(String question) {
        INDArray input = textToVector(question);
        INDArray output = model.output(input);

        Map<String, Double> probabilities = new HashMap<>();

        for (Map.Entry<Integer, String> entry : indexToCategory.entrySet()) {
            int index = entry.getKey();
            String category = entry.getValue();
            double probability = output.getDouble(0, index);
            probabilities.put(category, probability);
        }

        return probabilities;
    }

    /**
     * Evaluate model accuracy
     */
    public void evaluate(List<QAPair> testData) {
        System.out.println("\nEvaluating model...");

        int correct = 0;
        int total = testData.size();

        for (QAPair pair : testData) {
            String predicted = predict(pair.question);
            if (predicted.equals(pair.category)) {
                correct++;
            } else {
                System.out.println("Question: " + pair.question);
                System.out.println("Expected: " + pair.category +
                        ", Predicted: " + predicted);
            }
        }

        double accuracy = (double) correct / total * 100;
        System.out.printf("\nAccuracy: %.2f%% (%d/%d)\n", accuracy, correct, total);
    }

    /**
     * Save model to file
     */
    public void saveModel(String filepath) throws Exception {
        model.save(new java.io.File(filepath));
        System.out.println("Model saved to: " + filepath);
    }

    /**
     * Load model from file
     */
    public void loadModel(String filepath) throws Exception {
        model = MultiLayerNetwork.load(new java.io.File(filepath), true);
        System.out.println("Model loaded from: " + filepath);
    }
}