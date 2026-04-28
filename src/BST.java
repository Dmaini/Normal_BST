public class BST {
    public class Node {
        int value;
        Node left;
        Node right;
        int height;

        public Node(int value) {
            this.value = value;
        }


        public int getValue() {
            return value;
        }
        public Node() {
        }
    }

        public int height(Node node){
            //base condition
            if (node==null){
                return -1;
            }
            return node.height;
        }
        public boolean isempty(){
            return root==null;
        }



        private Node root;



        //1. make the function to insert a node in the tree systematically.
        public void insert(int value){
            root= insert(value,root);
        }
        private Node insert(int value, Node node){
            //to insert systematically we need a base condition
            if (node==null){
                node= new Node(value);
                return node;
            }
            if (value< node.value){
                node.left= insert(value,node.left);
            }
            if (value> node.value) {
                node.right = insert(value, node.right);
            }

            node.height=Math.max(height(node.left),height(node.right))+1;
            return node;
        }
        public void balance(){
            balance(root);
        }
        private boolean balance(Node node){
            //base condition
            if(node==null){
                return true;
            }
            return Math.abs(height(node.left)-height(node.right))<=1 && balance(node.left) && balance(node.right);
        }

        public void display(){
            display(root,"root node :");
        }
        private void display(Node node,String details){
            //base condition will be
            if (node==null){
                return;
            }
            display(node.left,"left child of"+node.value+":");
            display(node.right,"right child of"+node.value+":");
        }

        public void insert(int[] nums){
            for (int i = 0; i < nums.length-1; i++) {
                this.insert(nums[i]);
            }
        }


}
