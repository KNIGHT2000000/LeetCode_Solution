class Solution {
    public String minWindow(String s, String t) {
        int m=s.length();
        int n=t.length();
        if(n>m){
            return "";
        }


      
        // first edge case covered
        // we will have to use both shrink and expand here
        // as weneed both minimum window size nd expand window
        // window size should be considered as the size of t including duplicates 
     int[] mapcount =new int[128];
     // this is ussed to track frequency of each of char in the t
    for(char ch : t.toCharArray()){
        mapcount[ch]++;
     }
     int left=0;
    int minLen = Integer.MAX_VALUE;
     int count=n;
     int startIndex = 0;
     // this count keep tracks of wheter all elements of t are there in mapcount;
       for(int right=0;right<m;right++){
        char rightChar=s.charAt(right);
        // rightmostcharacter
        if(mapcount[rightChar]>0){
            //we have already this 
            count--;
            //count required ghat gaya
        }
        mapcount[rightChar]--; 
        while(count==0){
            if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    startIndex = left;
                }
            char leftwala=s.charAt(left);
            // we got left one
            if(mapcount[leftwala]==0){
                count++;
            }
            mapcount[leftwala]++;
            //restore 
            // when we need shrinking
            // left
            left++;
        }
         
       }
       return  minLen==Integer.MAX_VALUE ? "" :s.substring(startIndex,startIndex+minLen);
    }
}