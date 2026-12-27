class Solution {
    public int missingNumber(int[] nums) {
        // Arrays.sort(nums);
        // int i=0;
        // for( ;i<nums.length;i++){
        //     if(nums[i]!=i){
        //         return i;
        //     }
        // }
        // return i;
        int[] freq=new int[nums.length+1];
        for(int i=0;i<nums.length;i++){
            freq[nums[i]]=1;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]==0){
                return i;
            }
            
        }
        return -1;
    }
}