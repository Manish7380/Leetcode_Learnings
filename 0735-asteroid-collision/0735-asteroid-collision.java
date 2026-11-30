class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<asteroids.length; i++){
            boolean isSurvive = true;
            // Collision occurs only when the previous asteroid moves right
            // and the current asteroid moves left
            while(!st.isEmpty() && asteroids[i] < 0 && st.peek() > 0){
            if(Math.abs(st.peek()) < Math.abs(asteroids[i])){
                // Previous asteroid gets destroyed
                st.pop();
            }
            else if(Math.abs(st.peek()) == Math.abs(asteroids[i])){
                // Both asteroids get destroyed
                st.pop();
                isSurvive = false;
                break;
            }
            else{
                // Current asteroid gets destroyed
                isSurvive = false;
                break;
            }
            }
            if(isSurvive){
                st.push(asteroids[i]);
            }
        }
        int[] arr = new int[st.size()];
        for(int i=0; i<st.size(); i++){
            arr[i] = st.get(i);
        }
        return arr;
    }
}