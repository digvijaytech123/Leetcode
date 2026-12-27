class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        boolean[] freq = new boolean[n+1];
        for(int i=0;i<n;i++){
            freq[nums[i]] = true;
        }
        for(int i=0;i<=n;i++){
            if(!freq[i]){
                return i;
            }
        }
        return -1;
        }
    }
