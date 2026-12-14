class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length()) return false;
        int freq[] = new int[26];
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            if(c>='a' && c<='z'){
                freq[c-'a']++;
            }
        }
        for(int i = 0;i<t.length();i++){
            char c2 = t.charAt(i);
            if(c2>='a' && c2<='z'){
                freq[c2-'a']--;
                if(freq[c2-'a']<0) return false;
            }
        }
        return true;
    }
}
