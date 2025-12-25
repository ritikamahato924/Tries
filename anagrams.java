import java.util.*;

// Group anagrams
public class anagrams {
    static class Node {
        Node children[] = new Node[26];
        boolean eow = false;
        List<String> group = new ArrayList<>();

        public Node() {
            for(int i=0; i<children.length; i++) {
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String word) {
        char arr[] = word.toCharArray();
        Arrays.sort(arr);
        String key = new String(arr);

        Node curr = root;
        for(char ch : key.toCharArray()) {
            int idx = ch - 'a'; // it give us index for e.g --> a - a => 97-97 = 0th index
            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }

            curr = curr.children[idx];
        }

        curr.eow = true;
        curr.group.add(word);
    }

    public static void collect(Node root, List<List<String>> result) {
        if(root == null) {
            return;
        }

        if(root.eow && !root.group.isEmpty()) {
            result.add(root.group);
        }

        for(Node child : root.children) {
            collect(child, result);
        }
    }

    public static List<List<String>> groupAnagrams(String strs[]) {

        for(int i=0; i<strs.length; i++) {
            insert(strs[i]);
        }

        List<List<String>> result = new ArrayList<>();
        collect(root, result);
        return result;
    }

    public static void main(String[] args) {
        String strs[] = {"eat", "tea", "tan", "ate", "nat", "bat"};

        List<List<String>> ans = groupAnagrams(strs);
        System.out.print(ans);

        
    }
}
