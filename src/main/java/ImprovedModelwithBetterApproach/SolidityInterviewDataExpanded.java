package ImprovedModelwithBetterApproach;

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
