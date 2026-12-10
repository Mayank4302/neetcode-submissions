/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {  
    boolean ans=false;
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        ans=false;
        check(root,subRoot);
        return ans;
    }

    public void check(TreeNode node1,TreeNode node2){
        if(node1==null)return;

        if(node1.val==node2.val){
            if(helper(node1,node2)){
                ans=true;
            }
        }
        check(node1.left,node2);
        check(node1.right,node2);
    }

    public boolean helper(TreeNode node1 , TreeNode node2){
        if(node1==null && node2==null){
            return true;
        }
        if(node1==null || node2==null || node1.val!=node2.val) return false;

        return helper(node1.left,node2.left) && helper(node1.right,node2.right);
    }
}
