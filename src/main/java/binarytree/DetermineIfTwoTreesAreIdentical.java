package binarytree;

public class DetermineIfTwoTreesAreIdentical {


    public static boolean isTwoTressIdentical(TreeNode root1, TreeNode root2){

        if(root1 == null && root2 == null){
            return true;
        }else if((root1 == null && root2 != null) || (root1 != null && root2 == null)){
            return false;
        }else if(root1.val != root2.val){
            return false;
        }else {

            boolean isLeftIdentical =  isTwoTressIdentical(root1.left,root2.left);
            boolean isRightIdentical = isTwoTressIdentical(root1.right,root2.right);

            if(isRightIdentical && isLeftIdentical && root2.val == root1.val){
                return true;
            }else {
                return false;
            }
        }
    }


    public static void main(String[] args) {
        TreeNode root1 = new TreeNode(10);
        root1.left = new TreeNode(20);
        root1.right = new TreeNode(301);

        TreeNode root2 = new TreeNode(10);
        root2.left = new TreeNode(20);
        root2.right = new TreeNode(30);

        System.out.println( isTwoTressIdentical(root1,root2));



    }
}
