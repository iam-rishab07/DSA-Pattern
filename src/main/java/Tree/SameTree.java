package Tree;

// leetCode 100
public class SameTree {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val!=q.val) return false;
        boolean leftN = isSameTree(p.left,q.left);
        boolean rightN = isSameTree(p.right,q.right);

        return leftN && rightN;
    }
}
