package trees;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

//todo: given a list/array of numbers, from that we have to generate possible number of bst
public class CombinationOfBst {


    public static void main(String[] args) {
        int[] numbers = new int[]{9, 3, 4, 5};
        Arrays.sort(numbers);
        List<Node> list = generateBstList(numbers, 0, numbers.length - 1);

        for (Node node : list) {
            traverseRecursively(node, 0);
            System.out.println("-----------------");
        }
    }

    public static List<Node> generateBstList(int[] numbers, int start, int end) {
        List<Node> bstList = new ArrayList<Node>();
        if (start > end) {
            bstList.add(null);
            return bstList;
        }

        for (int i = start; i <= end; i++) {
            List<Node> leftNodeList = generateBstList(numbers, start, i - 1);
            List<Node> rightNodeList = generateBstList(numbers, i + 1, end);

            for (Node left : leftNodeList) {
                for (Node right : rightNodeList) {
                    Node root = new Node(numbers[i]);
                    root.left = left;
                    root.right = right;
                    bstList.add(root);
                }

            }
        }
        return bstList;
    }

    public static void traverseRecursively(Node current, int depth) {
        if (current == null) {
            return;
        }
        traverseRecursively(current.left, depth + 1);
        System.out.println("    ".repeat(depth) + current.data);
        traverseRecursively(current.right, depth + 1);
    }
}
