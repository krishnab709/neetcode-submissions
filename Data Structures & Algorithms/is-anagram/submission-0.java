class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> ss=new HashMap<>();
        HashMap<Character,Integer> tt=new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        char[] a= s.toCharArray();
        char[] b= t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a,b);



    }
}
