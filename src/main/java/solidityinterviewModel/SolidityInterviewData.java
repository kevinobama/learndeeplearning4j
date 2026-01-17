package solidityinterviewModel;

import java.util.ArrayList;
import java.util.List;

/**
 * Solidity interview questions and answers dataset
 */
public class SolidityInterviewData {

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

    /**
     * Get training dataset for Solidity interview questions
     */
    public static List<QAPair> getTrainingData() {
        List<QAPair> data = new ArrayList<>();

        // Basic Solidity Questions
        data.add(new QAPair(
                "What is Solidity?",
                "Solidity is an object-oriented, high-level programming language for implementing smart contracts on blockchain platforms, primarily Ethereum.",
                "BASICS"
        ));

        data.add(new QAPair(
                "What are the main data types in Solidity?",
                "Main data types include: uint (unsigned integer), int (signed integer), bool (boolean), address, bytes, string, array, mapping, struct, and enum.",
                "BASICS"
        ));

        data.add(new QAPair(
                "What is the difference between memory and storage?",
                "Storage is persistent and stored on blockchain (expensive). Memory is temporary and exists only during function execution (cheaper).",
                "BASICS"
        ));

        // Intermediate Questions
        data.add(new QAPair(
                "What is a modifier in Solidity?",
                "A modifier is a reusable code that can change the behavior of functions. It's commonly used for access control and validation.",
                "INTERMEDIATE"
        ));

        data.add(new QAPair(
                "Explain the difference between view and pure functions",
                "View functions can read state but not modify it. Pure functions cannot read or modify state, only work with parameters.",
                "INTERMEDIATE"
        ));

        data.add(new QAPair(
                "What is a fallback function?",
                "A fallback function is executed when a contract receives Ether without any data or when no function matches the call.",
                "INTERMEDIATE"
        ));

        // Advanced Questions
        data.add(new QAPair(
                "What is reentrancy attack and how to prevent it?",
                "Reentrancy is when external contract calls back into the calling contract before completion. Prevent using checks-effects-interactions pattern or ReentrancyGuard.",
                "ADVANCED"
        ));

        data.add(new QAPair(
                "What is delegatecall and how is it different from call?",
                "delegatecall executes code in another contract but in the context of the calling contract (preserving msg.sender and storage). call executes in called contract's context.",
                "ADVANCED"
        ));

        data.add(new QAPair(
                "Explain gas optimization techniques",
                "Use appropriate data types, pack variables, use events instead of storage, minimize storage writes, use immutable/constant, batch operations, and use libraries.",
                "ADVANCED"
        ));

        // ERC Standards
        data.add(new QAPair(
                "What is ERC-20?",
                "ERC-20 is a standard for fungible tokens on Ethereum, defining functions like transfer, approve, and balanceOf.",
                "STANDARDS"
        ));

        data.add(new QAPair(
                "What is ERC-721?",
                "ERC-721 is a standard for non-fungible tokens (NFTs), where each token is unique and has distinct properties.",
                "STANDARDS"
        ));

        // Security
        data.add(new QAPair(
                "What are common security vulnerabilities in Solidity?",
                "Common vulnerabilities include reentrancy, integer overflow/underflow, front-running, access control issues, and unchecked external calls.",
                "SECURITY"
        ));

        data.add(new QAPair(
                "What is the purpose of SafeMath?",
                "SafeMath is a library that prevents integer overflow and underflow by reverting transactions when arithmetic operations exceed type limits.",
                "SECURITY"
        ));

        return data;
    }

    /**
     * Get all unique categories
     */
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
