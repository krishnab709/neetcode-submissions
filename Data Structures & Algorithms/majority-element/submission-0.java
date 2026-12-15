class Solution {
    public int majorityElement(int[] nums) {
        int half=nums.length/2;
        HashMap<Integer,Integer> map= new HashMap<>();
        
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            if(freq>half){
                return num;
            }
        }
        return -1;
    }
}