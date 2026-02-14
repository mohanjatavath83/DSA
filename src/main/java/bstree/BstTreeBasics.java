package bstree;


class BinarySearchTree {
    TreeNode root;
    public boolean add(int val) {
        if (this.root == null) {
            this.root = new TreeNode(val);
        } else {
            TreeNode temp = this.root;
            while (true) {
                if (temp.val > val) {
                    if (temp.left == null) {
                        temp.left = new TreeNode(val);
                        return true;
                    } else {
                        temp = temp.left;
                    }
                } else {
                    if (temp.right == null) {
                        temp.right = new TreeNode(val);
                        return true;
                    } else {
                        temp = temp.right;
                    }
                }
            }
        }
        return true;
    }

    private void inorder(TreeNode root){
        if(root!=null){
            inorder(root.left);
            System.out.print(root.val+" ");
            inorder(root.right);
        }
    }

    public void print(){
        inorder(this.root);
    }
}


public class BstTreeBasics {

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.add(10);
        bst.add(30);
        bst.add(90);
        bst.add(54);
        bst.add(65);
        bst.add(32);

        bst.print();

    }
}
