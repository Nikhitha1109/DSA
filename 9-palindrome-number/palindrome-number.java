class Solution {
    public boolean isPalindrome(int x) {
        while(x>=0){
            String y=Integer.toString(x);
            String rev="";
            for(int i=y.length()-1;i>=0;i--){
                rev+=y.charAt(i);
            }
            if(y.equals(rev)){
                return true;
            }else{
                return false;
            }
            
        }
        return false;
    }
}