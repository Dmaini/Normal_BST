import org.w3c.dom.Node;

import java.util.Scanner;

public class binerytree {
    public binerytree() {
    }

    public static class Node{
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
        }

        private Node root;

        //to insert the element
        public void populate(Scanner sc){
            System.out.println("please enter the root value ");
            int value= sc.nextInt();
            root=new Node(value);
            populate(sc,root);
        }
        public void populate(Scanner sc,Node node){
            System.out.println("do you want to add the new left node to the root node"+ node.value);
            boolean left= sc.nextBoolean();
            if(left){
                int value = sc.nextInt();
                node.left= new Node(value);
                populate(sc,node.left);
            }

            //if u want to insert at right to the current node
            System.out.println("do you want to add the new right node to the root node"+ node.value);
            boolean right= sc.nextBoolean();
            if(right){
                System.out.println("please enter the value of left node"+ node.value);
                int value = sc.nextInt();
                node.right= new Node(value);
                populate(sc,node.right);
            }
        }
    }
}
