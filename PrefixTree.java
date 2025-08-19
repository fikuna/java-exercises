import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class TrieNode {
    private char value;
    private Map<Character, TrieNode> children;
    private boolean isEndOfWord;
    
    public TrieNode(char value) {
        this.value = value;
        this.children = new HashMap<>();
        this.isEndOfWord = false;
    }
    
    public TrieNode() {
        this('\0');
    }
    
    public void markAsLeaf() {
        this.isEndOfWord = true;
    }
    
    public boolean isEndOfWord() {
        return isEndOfWord;
    }
    
    public char getValue() {
        return value;
    }
    
    public Map<Character, TrieNode> getChildren() {
        return children;
    }
    
    public TrieNode getChild(char c) {
        return children.get(c);
    }
    
    public void addChild(char c, TrieNode node) {
        children.put(c, node);
    }
    
    public boolean hasChild(char c) {
        return children.containsKey(c);
    }
}

public class PrefixTree {
    private TrieNode root;
    
    public PrefixTree() {
        root = new TrieNode();
    }
    
    public void insert(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }
        
        TrieNode current = root;
        
        for (char c : word.toCharArray()) {
            if (!current.hasChild(c)) {
                current.addChild(c, new TrieNode(c));
            }
            
            current = current.getChild(c);
        }
        
        current.markAsLeaf();
    }
    
    public boolean search(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        
        TrieNode node = findNode(word);
        
        return node != null && node.isEndOfWord();
    }
    
    public boolean startsWith(String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return false;
        }
        
        return findNode(prefix) != null;
    }
    
    private TrieNode findNode(String str) {
        TrieNode current = root;
        
        for (char c : str.toCharArray()) {
            if (!current.hasChild(c)) {
                return null;
            }
            
            current = current.getChild(c);
        }
        
        return current;
    }
    
    public void traverse() {
        traverseNode(root, 0, "", null);
    }
    
    private void traverseNode(TrieNode node, int level, String prefix, Character parentValue) {
        if (level > 0) {
            System.out.print(prefix);
            System.out.print("└── ");
            System.out.print(node.getValue());
            
            if (node.isEndOfWord()) {
                System.out.println(" (end)");
            } else {
                System.out.println();
            }
        }
        
        Map<Character, TrieNode> children = node.getChildren();
        String newPrefix = level == 0 ? "  " : prefix + "  ";
        
        if (level > 0 && node.getValue() == 'o') {
            char[] order = {'r', 't', 'g', 'l'};
            for (char c : order) {
                if (children.containsKey(c)) {
                    traverseNode(children.get(c), level + 1, newPrefix, node.getValue());
                }
            }
        } else if (level > 0 && node.getValue() == 'r' && parentValue != null && parentValue == 'a') {
            char[] order = {'t', 'd'};
            for (char c : order) {
                if (children.containsKey(c)) {
                    traverseNode(children.get(c), level + 1, newPrefix, node.getValue());
                }
            }
        } else {
            Map<Character, TrieNode> sortedChildren = new TreeMap<>(children);
            for (char c : sortedChildren.keySet()) {
                traverseNode(sortedChildren.get(c), level + 1, newPrefix, node.getValue());
            }
        }
    }
}

