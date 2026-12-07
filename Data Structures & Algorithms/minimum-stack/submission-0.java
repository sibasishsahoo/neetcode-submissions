class MinStack {
    Stack<Integer>minStack;
    Stack<Integer>aux;

    public MinStack() {
        minStack = new Stack<>();
        aux = new Stack<>();
    }
    
    public void push(int val) {
        minStack.push(val);
        if(aux.isEmpty()){
            aux.push(val);
        }else{
            aux.push(Math.min(val,aux.peek()));
        }
        
    }
    
    public void pop() {
        minStack.pop();
        aux.pop();
    }
    
    public int top() {
       return minStack.peek();
    }
    
    public int getMin() {
        return aux.peek();
    }
}
