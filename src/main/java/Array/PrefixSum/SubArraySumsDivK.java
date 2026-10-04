package Array.PrefixSum;

// 974. Sub Array Sums Divisible By K
import java.util.*;
public class SubArraySumsDivK {
    public int subArraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int sum = 0, cnt = 0;
        for(int i =0;i<nums.length;i++)
        {
            sum+=nums[i];
            int rem = sum % k;
            if(rem<0) rem += k;
            if(map.containsKey(rem))
            {
                cnt+=map.get(rem);
            }
            map.put(rem,map.getOrDefault(rem,0)+1);
        }
        return cnt;
    }
}
