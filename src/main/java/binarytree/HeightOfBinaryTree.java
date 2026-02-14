package binarytree;

public class HeightOfBinaryTree {


    public static int getHeight(TreeNode root){
        if(root == null){
            return 0;
        }else{

            int leftTreeHeight = getHeight(root.left);
            int rightTreeHeight = getHeight(root.right);
            return Math.max(leftTreeHeight,rightTreeHeight)+1;
        }
    }


    public static void main(String[] args) {
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(20);
        root.left.left = new TreeNode(30);
        root.left.left.left = new TreeNode(40);
        root.left.left.left.left = new TreeNode(50);
        root.left.left.left.left.left = new TreeNode(50);
        System.out.println(getHeight(root));


    }

}
