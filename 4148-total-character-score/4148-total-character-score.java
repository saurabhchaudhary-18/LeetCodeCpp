class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int cnt = 0;
        String str = "";
        int[] arr = new int[26];
        for(int i=0; i<word.length(); i++){
            arr[word.charAt(i)-'a']++;
        }
        for(int i=0; i<chars.length(); i++){
            if(str.indexOf(chars.charAt(i)-'a')==-1){
                cnt = cnt + Math.min(limits[i],arr[chars.charAt(i)-'a']);
                str = str + chars.charAt(i);
            }
            
        }
        return cnt;
    }
}