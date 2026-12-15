class Solution {
    public boolean isPalindrome(String s) {
        

        int start = 0;
        int end = s.length()-1;

        while(start < end){
            char left = s.charAt(start);
            char right = s.charAt(end);

            // Skip non-alphanumerical from left.
            if(!Character.isLetterOrDigit(left)){
                start++;
                continue;
            }
            
            // Skip non-alphanumerical from right.
            if(!Character.isLetterOrDigit(right)){
                end--;
                continue;
            }

            // Compare lowercased chars
            if(Character.toLowerCase(left)!=Character.toLowerCase(right)){
                return false;
            }
            start++;
            end--;
        }
        return true;


    }
}
