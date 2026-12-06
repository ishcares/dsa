
        class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) return "";

        int[] tfreq = new int[128];
        int[] sfreq = new int[128];

        for (int i = 0; i < t.length(); i++) {
            tfreq[t.charAt(i)]++;
        }

        int left = 0;
        int minvalue = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            sfreq[s.charAt(right)]++;

            while (isValid(sfreq,tfreq)) {

                if (right - left + 1 < minvalue) {
                    minvalue = right - left + 1;
                    start = left;
                }

                sfreq[s.charAt(left)]--;
                left++;
            }
        }

        return minvalue == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minvalue);
    }

    

private boolean isValid(int[] sfreq, int [] tfreq){
    for(int i = 0 ; i< 128 ; i++){
        if(sfreq[i] < tfreq[i]) return false;
    }
    return true;
}

}