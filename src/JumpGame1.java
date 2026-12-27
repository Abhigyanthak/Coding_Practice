public class JumpGame1 {
    public static boolean canJump(int[] nums) {
        //your code goes here
        int len = nums.length;
        int maxReach =0;
        for(int i =0 ; i<len; i++)
        {
            if(i>maxReach) return false;
            maxReach = Math.max(maxReach, i+nums[i]);

        }
        return true;
    }

    public static void main(String args[]){
        int arr []  = {3, 2, 1, 0, 4};
        boolean result = JumpGame1.canJump(arr);
        System.out.println(result);
    }
}
