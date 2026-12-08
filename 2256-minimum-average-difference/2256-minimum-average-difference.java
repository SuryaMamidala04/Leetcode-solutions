class Solution {
    public int minimumAverageDifference(int[] nums) {
       long sum = 0;
       for(int i : nums){
        sum += i;
       } 
       long fsum = 0;
       long ssum = 0;
       int p = 0;
       for(int i=0; i<nums.length; i++){
         fsum += nums[i];
         ssum = sum - fsum;
        //  System.out.println(fsum+" "+ssum);
         int fa = (int)(fsum/(i+1));
        //  System.out.println(fa);
        int sa=0;
         if(i!=(nums.length-1))
          sa = (int)(ssum/(nums.length-(i+1)));
        //    System.out.println(fa+" "+sa);
         nums[i] = Math.abs(fa-sa);
         if(nums[i]<nums[p]){
            p = i;
         }
       }
       System.out.println(Arrays.toString(nums));
       return p;
    }
}