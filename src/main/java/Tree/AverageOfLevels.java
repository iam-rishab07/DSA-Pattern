package Tree;

import java.util.*;
public class AverageOfLevels {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> res = new ArrayList<>();
        if(root==null) return res;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            int size = q.size();
            double total = 0, count = 0;
            for(int i=0;i<size;i++)
            {
                TreeNode node = q.poll();
                total+=node.val;
                count++;

                if(node.left!=null) q.offer(node.left);
                if(node.right!=null) q.offer(node.right);
            }
            double avg = total/count;
            res.add(avg);
        }
        return res;
    }
}
