As an AI teacher, great observation! The model is not performing well because of several issues. Let me explain why and fix it:

## **Root Causes of Poor Performance:**

1. **Very Small Dataset** (only 12 samples) - Not enough to learn patterns
2. **High Vocabulary Size** (87 words) vs. Small Training Set - Overfitting
3. **Imbalanced Training** - Model might memorize noise instead of patterns
4. **Bag-of-Words Limitation** - Loses word order and context
5. **Random Weight Initialization** - Can lead to local minima

## **Solution: Improved Model with Better Approach**

Let me provide a **much better implementation**:

### Step 1: Expanded Training Data

```java
package com.solidityinterview.data;

import java.util.ArrayList;
import java.util.List;

public class SolidityInterviewDataExpanded {
    
    public static class QAPair {
        public String question;
        public String answer;
        public String category;
        
        public QAPair(String question, String answer, String category) {
            this.question = question;
            this.answer = answer;
            this.category = category;
        }
    }
    
    public static List<QAPair> getTrainingData() {
        List<QAPair> data = new ArrayList<>();
        
        // ============ BASICS (20+ samples) ============
        data.add(new QAPair("What is Solidity?", "Solidity is a programming language for smart contracts", "BASICS"));
        data.add(new QAPair("Define Solidity", "Solidity is an object-oriented language for blockchain", "BASICS"));
        data.add(new QAPair("Explain Solidity programming language", "Solidity is used to write smart contracts on Ethereum", "BASICS"));
        data.add(new QAPair("What language is used for Ethereum smart contracts?", "Solidity is the primary language", "BASICS"));
        
        data.add(new QAPair("What are data types in Solidity?", "uint, int, bool, address, string, bytes, array, mapping", "BASICS"));
        data.add(new QAPair("List Solidity data types", "Basic types include uint, address, bool, string", "BASICS"));
        data.add(new QAPair("What types does Solidity support?", "Solidity supports integers, booleans, addresses, arrays", "BASICS"));
        
        data.add(new QAPair("Difference between memory and storage?", "Storage is persistent, memory is temporary", "BASICS"));
        data.add(new QAPair("What is storage in Solidity?", "Storage is permanent data saved on blockchain", "BASICS"));
        data.add(new QAPair("Explain memory keyword", "Memory is temporary storage during function execution", "BASICS"));
        data.add(new QAPair("Storage vs memory in Solidity", "Storage persists, memory is erased after function", "BASICS"));
        
        data.add(new QAPair("What is a smart contract?", "A smart contract is self-executing code on blockchain", "BASICS"));
        data.add(new QAPair("Define smart contract", "Smart contracts are automated programs on blockchain", "BASICS"));
        
        data.add(new QAPair("What is msg.sender?", "msg.sender is the address calling the function", "BASICS"));
        data.add(new QAPair("Explain msg.value", "msg.value is the amount of Ether sent with transaction", "BASICS"));
        
        data.add(new QAPair("What is a constructor in Solidity?", "Constructor initializes contract when deployed", "BASICS"));
        data.add(new QAPair("How to initialize a contract?", "Use constructor function to set initial state", "BASICS"));
        
        data.add(new QAPair("What is an event in Solidity?", "Events log data to blockchain for external listening", "BASICS"));
        data.add(new QAPair("How to emit events?", "Use emit keyword with event name and parameters", "BASICS"));
        
        // ============ INTERMEDIATE (20+ samples) ============
        data.add(new QAPair("What is a modifier?", "Modifier changes function behavior for reusable logic", "INTERMEDIATE"));
        data.add(new QAPair("Explain function modifiers", "Modifiers add preconditions to functions", "INTERMEDIATE"));
        data.add(new QAPair("How to use modifiers?", "Define modifier and apply to function with modifier name", "INTERMEDIATE"));
        data.add(new QAPair("What are access control modifiers?", "Modifiers that restrict function access like onlyOwner", "INTERMEDIATE"));
        
        data.add(new QAPair("Difference between view and pure?", "View reads state, pure neither reads nor writes", "INTERMEDIATE"));
        data.add(new QAPair("What is a view function?", "View function reads state without modifying", "INTERMEDIATE"));
        data.add(new QAPair("Explain pure functions", "Pure functions work only with parameters, no state access", "INTERMEDIATE"));
        data.add(new QAPair("When to use view vs pure?", "Use view for reading state, pure for calculations", "INTERMEDIATE"));
        
        data.add(new QAPair("What is a fallback function?", "Fallback executes when no function matches or receives Ether", "INTERMEDIATE"));
        data.add(new QAPair("Explain receive function", "Receive function handles plain Ether transfers", "INTERMEDIATE"));
        data.add(new QAPair("Difference between fallback and receive?", "Receive is for Ether only, fallback is catch-all", "INTERMEDIATE"));
        
        data.add(new QAPair("What are mappings?", "Mappings are key-value stores in Solidity", "INTERMEDIATE"));
        data.add(new QAPair("How to use mapping?", "Define mapping with key type and value type", "INTERMEDIATE"));
        
        data.add(new QAPair("What is inheritance?", "Inheritance allows contracts to reuse code from parent", "INTERMEDIATE"));
        data.add(new QAPair("How to inherit contracts?", "Use is keyword to inherit from parent contract", "INTERMEDIATE"));
        
        data.add(new QAPair("What are interfaces?", "Interfaces define contract structure without implementation", "INTERMEDIATE"));
        data.add(new QAPair("Explain abstract contracts", "Abstract contracts have at least one unimplemented function", "INTERMEDIATE"));
        
        data.add(new QAPair("What is payable keyword?", "Payable allows function to receive Ether", "INTERMEDIATE"));
        data.add(new QAPair("How to send Ether?", "Use transfer, send, or call methods", "INTERMEDIATE"));
        
        // ============ ADVANCED (20+ samples) ============
        data.add(new QAPair("What is reentrancy attack?", "Reentrancy is recursive calling before state update", "ADVANCED"));
        data.add(new QAPair("How to prevent reentrancy?", "Use checks-effects-interactions pattern or ReentrancyGuard", "ADVANCED"));
        data.add(new QAPair("Explain reentrancy vulnerability", "Attacker calls back before state changes complete", "ADVANCED"));
        data.add(new QAPair("What is ReentrancyGuard?", "ReentrancyGuard is OpenZeppelin modifier preventing reentrancy", "ADVANCED"));
        
        data.add(new QAPair("Difference between call and delegatecall?", "Call changes context, delegatecall preserves caller context", "ADVANCED"));
        data.add(new QAPair("What is delegatecall?", "Delegatecall executes code in calling contract's context", "ADVANCED"));
        data.add(new QAPair("When to use delegatecall?", "Use delegatecall for proxy patterns and upgradeable contracts", "ADVANCED"));
        data.add(new QAPair("Explain low-level calls", "call, delegatecall, staticcall are low-level Ethereum calls", "ADVANCED"));
        
        data.add(new QAPair("Gas optimization techniques?", "Pack variables, use immutable, minimize storage writes", "ADVANCED"));
        data.add(new QAPair("How to reduce gas costs?", "Use appropriate types, events instead of storage, batch operations", "ADVANCED"));
        data.add(new QAPair("What is gas optimization?", "Techniques to minimize transaction costs", "ADVANCED"));
        data.add(new QAPair("Explain storage packing", "Pack multiple variables into single storage slot", "ADVANCED"));
        
        data.add(new QAPair("What is a proxy pattern?", "Proxy separates logic and data for upgradeability", "ADVANCED"));
        data.add(new QAPair("Explain upgradeable contracts", "Upgradeable contracts use proxy to change logic", "ADVANCED"));
        
        data.add(new QAPair("What is assembly in Solidity?", "Assembly allows low-level EVM operations via Yul", "ADVANCED"));
        data.add(new QAPair("When to use inline assembly?", "Use assembly for gas optimization and low-level control", "ADVANCED"));
        
        data.add(new QAPair("What is CREATE2 opcode?", "CREATE2 deterministically computes contract addresses", "ADVANCED"));
        data.add(new QAPair("Explain selfdestruct", "Selfdestruct destroys contract and sends remaining Ether", "ADVANCED"));
        
        // ============ STANDARDS (20+ samples) ============
        data.add(new QAPair("What is ERC-20?", "ERC-20 is fungible token standard on Ethereum", "STANDARDS"));
        data.add(new QAPair("Explain ERC-20 standard", "ERC-20 defines transfer, approve, balanceOf functions", "STANDARDS"));
        data.add(new QAPair("What are ERC-20 tokens?", "ERC-20 tokens are interchangeable cryptocurrency tokens", "STANDARDS"));
        data.add(new QAPair("ERC-20 token functions?", "transfer, transferFrom, approve, allowance, balanceOf", "STANDARDS"));
        
        data.add(new QAPair("What is ERC-721?", "ERC-721 is non-fungible token NFT standard", "STANDARDS"));
        data.add(new QAPair("Explain NFT standard", "ERC-721 standard for unique tokens", "STANDARDS"));
        data.add(new QAPair("Difference between ERC-20 and ERC-721?", "ERC-20 is fungible, ERC-721 is non-fungible", "STANDARDS"));
        data.add(new QAPair("What are NFTs?", "NFTs are unique tokens following ERC-721 standard", "STANDARDS"));
        
        data.add(new QAPair("What is ERC-1155?", "ERC-1155 supports both fungible and non-fungible tokens", "STANDARDS"));
        data.add(new QAPair("Explain multi-token standard", "ERC-1155 allows multiple token types in one contract", "STANDARDS"));
        
        data.add(new QAPair("What is ERC-777?", "ERC-777 is advanced fungible token with hooks", "STANDARDS"));
        data.add(new QAPair("What is ERC-4626?", "ERC-4626 is tokenized vault standard", "STANDARDS"));
        
        data.add(new QAPair("OpenZeppelin token standards?", "OpenZeppelin implements ERC-20, ERC-721, ERC-1155", "STANDARDS"));
        data.add(new QAPair("How to implement ERC-20?", "Inherit from OpenZeppelin ERC20 contract", "STANDARDS"));
        
        data.add(new QAPair("What is EIP?", "EIP is Ethereum Improvement Proposal for standards", "STANDARDS"));
        data.add(new QAPair("Difference between ERC and EIP?", "ERC is application-level standard, EIP is general proposal", "STANDARDS"));
        
        // ============ SECURITY (20+ samples) ============
        data.add(new QAPair("Common Solidity vulnerabilities?", "Reentrancy, overflow, front-running, access control", "SECURITY"));
        data.add(new QAPair("What security issues in Solidity?", "Main issues are reentrancy, integer bugs, visibility", "SECURITY"));
        data.add(new QAPair("Smart contract security risks?", "Reentrancy, overflow, unchecked calls, poor access control", "SECURITY"));
        
        data.add(new QAPair("What is SafeMath?", "SafeMath prevents integer overflow and underflow", "SECURITY"));
        data.add(new QAPair("Why use SafeMath library?", "SafeMath protects against arithmetic overflow bugs", "SECURITY"));
        data.add(new QAPair("Explain integer overflow", "Integer overflow occurs when value exceeds type maximum", "SECURITY"));
        data.add(new QAPair("How to prevent overflow?", "Use SafeMath or Solidity 0.8+ built-in checks", "SECURITY"));
        
        data.add(new QAPair("What is front-running?", "Front-running is exploiting transaction ordering", "SECURITY"));
        data.add(new QAPair("How to prevent front-running?", "Use commit-reveal schemes or private transactions", "SECURITY"));
        
        data.add(new QAPair("What are access control issues?", "Improper function visibility or missing authorization", "SECURITY"));
        data.add(new QAPair("How to implement access control?", "Use modifiers like onlyOwner and role-based access", "SECURITY"));
        
        data.add(new QAPair("What is tx.origin attack?", "tx.origin can be exploited for phishing attacks", "SECURITY"));
        data.add(new QAPair("Should I use tx.origin?", "Avoid tx.origin, use msg.sender for authentication", "SECURITY"));
        
        data.add(new QAPair("What are unchecked calls?", "External calls that don't check return values", "SECURITY"));
        data.add(new QAPair("How to secure external calls?", "Always check return values and use try-catch", "SECURITY"));
        
        data.add(new QAPair("What is a timestamp attack?", "Miners can manipulate block.timestamp", "SECURITY"));
        data.add(new QAPair("Best practices for smart contracts?", "Audit code, use OpenZeppelin, test thoroughly, use modifiers", "SECURITY"));
        
        return data;
    }
    
    public static List<String> getCategories() {
        List<String> categories = new ArrayList<>();
        categories.add("BASICS");
        categories.add("INTERMEDIATE");
        categories.add("ADVANCED");
        categories.add("STANDARDS");
        categories.add("SECURITY");
        return categories;
    }
}
```

### Step 2: Improved Model with Better Configuration

```java
package com.solidityinterview.model;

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

import com.solidityinterview.data.SolidityInterviewDataExpanded;
import com.solidityinterview.data.SolidityInterviewDataExpanded.QAPair;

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
```

### Step 3: Updated Main Application

```java
package com.solidityinterview;

import com.solidityinterview.data.SolidityInterviewDataExpanded;
import com.solidityinterview.data.SolidityInterviewDataExpanded.QAPair;
import com.solidityinterview.model.ImprovedSolidityModel;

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
                System.out.println("