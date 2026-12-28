class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> hs = new HashSet<>();
        int longest = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            hs.add(nums[i]);
        }
        for(int current:hs){
            if(!hs.contains(current-1)){
                int currentno = current;
                int length = 1;
            while(hs.contains(currentno+1)){
                currentno = currentno +1;
                length++;
            }
            longest = Math.max(longest,length);
        }
    }
    return longest;
}
}