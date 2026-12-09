public class LongestSubStringWithoutRepeatingCharacter
{
    public static int longestSubString(String s){

        int right=0;
        int left=0;
        int max=0;

        int hash[] = new int[256];
        java.util.Arrays.fill(hash, -1);

        while(right < s.length()){
            if(hash[s.charAt(right)] != -1){
                if(hash[s.charAt(right)] >= left){
                    left= hash[s.charAt(right)]+1;
                }
            }

            int len = right-left+1;
            max= Math.max(len,max);
            hash[s.charAt(right)] = right;
            right++;
        }
      return max;
    }

    public static void main(String args[]){
        String s ="s";
        int result=LongestSubStringWithoutRepeatingCharacter.longestSubString(s);
        System.out.println(result);

    }

}
