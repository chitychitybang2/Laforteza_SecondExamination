package laforteza_secondexamination;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Laforteza_SecondExamination {

   
    public static void main(String[] args) {
          Scanner scan = new Scanner(System.in);
        Tree tr = new Tree();
        
        System.out.println("Enter a passage: ");
        String phrase = scan.nextLine();
        
        phrase = phrase.replaceAll("[.,?!]", " ");
        String [] word = phrase.split(" ");
        
        Set<String> phrases = new HashSet<>();
        for (String words : word) {
            if (!words.isEmpty()){
                phrases.add(words.toLowerCase());
            }
        }
        for (String words : word) {
            tr.insert(words);
        }
       
        tr.preOrder();
        tr.inOrder();
        tr.postOrder();
    }
}
    
    class Node {
    String data;
    Node left;
    Node right;
    
    public Node(String data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }   
    }

    class Tree{    
            
    Node root;
    
    public void insert(String data) {
        root = input(root,data.toLowerCase());
    }
    
    private Node input(Node root,String data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        if (data.compareTo(root.data) < 0) {
            root.left = input(root.left, data);
        } else if (data.compareTo(root.data) > 0) {
            root.right = input(root.right, data);
        }
        return root;   
    }
    
    
        public void inOrder(){
           
            System.out.print("\nInORder: ");
            InOrder(root);
            System.out.println();
        }
    
        private void InOrder(Node root){
            if (root != null) {
                InOrder(root.left);
                System.out.print(root.data + " ");
                InOrder(root.right);
            }
        }
        public void preOrder(){
            
            System.out.print("\nPreOrder: ");
            PreOrder(root);
            System.out.println();
        }
        
        private void PreOrder(Node root){
            if (root != null) {
                System.out.print(root.data + " ");
                PreOrder(root.left);
                PreOrder(root.right);
        }
        }
        
        public void postOrder(){
          
            System.out.print("\nPostOder: ");
            PostOrder(root);
            System.out.println();
        }
        
        private void PostOrder(Node root) {
            if ( root != null) {
                PostOrder(root.left);
                PostOrder(root.right);
                System.out.print(root.data + " ");
            }
        }
    }


