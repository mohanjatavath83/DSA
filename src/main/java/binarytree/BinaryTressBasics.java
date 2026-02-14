package binarytree;


import java.util.ArrayDeque;
import java.util.Queue;

public class BinaryTressBasics {

    TreeNode root;


    public boolean add(int val){
        if(this.root == null){
            this.root = new TreeNode(val);
        }else{
            Queue<TreeNode> queue = new ArrayDeque<>();
            queue.add(this.root);
            while (!queue.isEmpty()){
                TreeNode temp = queue.poll();
                if(temp.left == null){
                    temp.left = new TreeNode(val);
                    return true;
                }else{
                    queue.add(temp.left);
                }

                if(temp.right == null) {
                    temp.right = new TreeNode(val);
                    return true;
                }else{
                    queue.add(temp.right);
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


    void print(){
        inorder(this.root);
    }


    public static void main(String[] args) {

        BinaryTressBasics tressBasics = new BinaryTressBasics();
        tressBasics.add(10);
        tressBasics.add(30);
        tressBasics.add(80);
        tressBasics.add(90);
        tressBasics.add(67);

        tressBasics.print();

    }

    /*

        Level 1
Problems
DONE: Height of Binary Tree
DONE : Determine if two trees are identical Solve
Mirror tree Solve
Symmetric Tree Solve
Diameter of tree Solve
Checked for Balanced tree Solve
Children Sum Parent Solve
Check for BST Solve
Array to BST Solve
Largest value in each level of binary tree Solve
Maximum GCD of siblings of a binary tree Solve
Zigzag Tree Traversal Solve
Inorder Successor in BST Solve
Kth Largest Element in a BST Solve
Level 2
Problems

Check if subtree Solve
Single Valued Subtree Solve
Unique BSTs Solve
Inorder Traversal (iterative) Solve
Preorder Traversal (iterative) Solve
Postorder Traversal(iterative) Solve
Vertical Traversal of a Binary Tree Solve
Boundary Traversal Solve
Construct Binary Tree from Parent array Solve
Construct Binary Tree from Preorder and Inorder Traversal Solve
Preorder Traversal and BST Solve
Construct tree from preorder traversal Solve
Minimum distance between two given nodes Solve
Maximum sum leaf to root path Solve
Odd Even Level Difference Solve
Lowest Common Ancestor of a Binary Tree Solve
Ancestors in Binary Tree Solve
Remove BST keys outside the given range Solve
Pair with given target in BST Solve
Sum Tree Solve
BST to greater sum tree Solve
BST to max heap Solve
Clone binary tree with random pointer Solve
Maximum sum of non adjacent nodes Solve
Largest BST in a Binary Tree Solve
Extreme nodes in alternate order Solve
Level 3
Problems

Connect nodes at same level Solve
Nodes at given distance in a Binary Tree Solve
Sorted Linked List to BST Solve
Binary Tree to Doubly Linked List Solve
Maximum sum path between two leaf nodes Solve
K-Sum Paths Solve
Number of turns in a binary tree Solve
Merge two BST’s Solve
Fixing two nodes of a BST Solve
Burn Binary Tree Solve

1.https://takeuforward.org/tree-series/top-tree-interview-questions-structured-path-with-video-solutions
2.https://leetcode.com/discuss/post/5072269/all-trees-questions-by-vishwas_726-qzm4/

     */
}
