class StockSpanner {
    Stack<Integer> st;
    public StockSpanner() {
        st = new Stack<>();
    }
    
    public int next(int price) {
        st.push(price);
        int cnt = 1;
        for(int i = st.size() -2; i>=0; i--){
            if(st.get(i) <= price){
                cnt++;
            }
            else{
                break;
            }
        }
        return cnt;
    }
    
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */