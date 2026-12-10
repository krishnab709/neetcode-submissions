class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> yoo= new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(yoo.contains(nums[i])){
                return true;
            }
            yoo.add(nums[i]);
        }
        return false;
    }
}
