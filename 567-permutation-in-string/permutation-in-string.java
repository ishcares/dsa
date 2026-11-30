class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k = s1.length();

        if(k>s2.length()){
            return false;
        }
        int[] s1freq = new int [26];
        int[] windowfreq = new int[26];

        for(int i = 0; i<k; i++){
            s1freq[s1.charAt(i)-'a']++;
            windowfreq[s2.charAt(i)-'a']++;
        }
      if(Arrays.equals(s1freq,windowfreq)){
        return true;
      }
      for(int right = k ; right < s2.length(); right++){
           windowfreq[s2.charAt(right-k)-'a']--;
           windowfreq[s2.charAt(right)-'a']++;

            if(Arrays.equals(s1freq,windowfreq)){
        return true;
      }
      }
      return false;
    }
}