class Solution {
    public boolean buddyStrings(String s, String goal) {
        if(s.length() != goal.length()){
            return false;
        }
        if(s.length() <= 1){
            return false;
        }
        int cnt =0;
        int i =0;
        int j =0;
        int first = -1;
        int second = -1;
        while(i < s.length() && j <goal.length()){
            if(s.charAt(i) != goal.charAt(j)){
                cnt++;
                if(cnt == 1){
                    first =i;
                }
                else if(cnt == 2){
                    second = i;
                }
                else{
                    return false;
                }
            }
           i++;
           j++;
        }
        if(cnt == 2){
            //if first of s equals to goal of second ans wise versa then its true
            return s.charAt(first) == goal.charAt(second) && goal.charAt(first) == s.charAt(second);
        }
        //if strings are already eequals
        if(cnt == 0){
            HashSet<Character> hs = new HashSet<>();
            for(int k =0; k<s.length(); k++){
                //if any dublicate char is present in s string then its true
                if(hs.contains(s.charAt(k))){
                    return true;
                }
                hs.add(s.charAt(k));
        }
        }
        return false;
    }
}