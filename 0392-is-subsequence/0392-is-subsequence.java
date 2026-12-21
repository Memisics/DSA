// //backtrack--
// class Solution1 {
//     static int i =0;
//     public boolean isSubsequence(String s, String t) {
//         i=0;
//         String temp ="";

//         return  dp(s, i, temp, t);
//     }

//     public boolean dp (String s, int i, String temp, String t){

//         if(temp.equals(s)){
//             return true;
//         }
//         else if(i==t.length()){
//             return false;
//         }
//         else {
//             return dp(s,i+1,temp + t.charAt(i),t) || dp(s,i+1,temp,t);
//             }
//     }
// }

//
class Solution {
    
    public boolean isSubsequence(String s, String t){
        int i = 0;
        int count = s.length();
        int j = 0;
        while(i<t.length() && j<s.length()){
            if(s.charAt(j)==t.charAt(i)){
                i++;
                j++;
                count--;
            }else{
                i++;
                }
        }
        if(count ==0){
            return true;
        }else return false;
    }
}