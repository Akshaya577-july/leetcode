class Solution {
    public String longestPalindrome(String s) {
        String t="#";
        for(int i=0;i<s.length();i++){
            t+=s.charAt(i)+"#";
        }
        int n=t.length();
        int[] p=new int[n];
        int r=0,c=0,max=0,center=0;
        for(int i=0;i<n;i++){
            int mirror=2*c-i;
        if(i<r){
            p[i]=Math.min(r-i,p[mirror]);
        }
        while(i+p[i]+1<n&&i-p[i]-1>=0&&t.charAt(i+p[i]+1)==t.charAt(i-p[i]-1)){
            p[i]++;
        }
        if(i+p[i]>r){
            r=i+p[i];
            c=i;
        }
        if(p[i]>max){
            max=p[i];
            center=i;
        }
        
        }
        int start=(center-max)/2;
        return s.substring(start,start+max);
    }
}