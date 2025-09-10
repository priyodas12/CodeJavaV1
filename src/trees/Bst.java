package trees;

import java.util.random.RandomGenerator;

public class Bst {

    private static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    Node root;

    public Bst(int value){
       root = new Node(value);
    }

    public void insert(int value){
        insertRecursively(root,value);
    }

    public void traverseBst(){
        if (root == null){
            System.out.println("empty bst");
            return;
        }else {
            traverseRecursively(root,0);
        }
    }

    public boolean searchNode(int nodeData){
        int count = 0;
        if (root == null){
            System.out.println("empty bst");
            return false;
        }else{
            return searchNodeRecursively(root,nodeData,count);
        }
    }

    private boolean searchNodeRecursively(Node current,int nodeData,int count) {
        if (current == null){
            System.out.println("pointing to null");
            return false;
        }

        if(current.data == nodeData){
            System.out.println("found after: "+count);
            return true;
        }
        else if (current.data > nodeData){
            return searchNodeRecursively(current.left,nodeData,count+1);
        }else{
            return searchNodeRecursively(current.right,nodeData,count+1);
        }
    }

    private Node insertRecursively(Node current,int value) {
        if (current == null){
            current = new Node(value);
            return current;
        }
        if(value<current.data){
            current.left = insertRecursively(current.left,value);
        }else{
            current.right=insertRecursively(current.right,value);
        }
        return current;
    }

    private void traverseRecursively(Node current,int depth) {
        if (current == null){
            return;
        }
        traverseRecursively(current.left,depth + 1);
        System.out.println("    ".repeat(depth)+current.data);
        traverseRecursively(current.right,depth + 1);
    }


    public static void main(String[] args) {
        Bst bst = new Bst(50);


        for (int i = 5; i < 10; i++) {
            bst.insert(RandomGenerator.getDefault().nextInt(1,100));
        }


        bst.insert(23);
        bst.traverseBst();
        System.out.println("found: "+bst.searchNode(23));
    }
}
