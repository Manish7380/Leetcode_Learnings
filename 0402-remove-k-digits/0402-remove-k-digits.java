class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        for(int i=0; i<num.length(); i++){
            char ch = num.charAt(i);
            while(!st.isEmpty() && k >0 && st.peek()-'0' > ch- '0'){
                st.pop();
                k--;
            }
            st.push(ch);
        }
        while(k > 0){    //in case the string is somethingh "123456" peek is always smaller so 
            st.pop();   //remove k times here.
            k--;
        }
        if(st.isEmpty()){
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.peek());          //it store the actual num in reverse order
            st.pop();
        }
        while(sb.length() > 0 && sb.charAt(sb.length()-1) == '0'){     //in sb "10000" after reversing 
            sb.deleteCharAt(sb.length()-1);      //its makes "000001" so just remove the start zeros.
        }
        sb.reverse();
        if(sb.length() == 0){
            return "0";
        }
        return sb.toString();
    }
}