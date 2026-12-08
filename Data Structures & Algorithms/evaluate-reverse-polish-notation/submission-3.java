class Solution {
    public int evalRPN(String[] tokens) {
      Stack<String>stack = new Stack<>();
      for(String token:tokens){
        if(!token.equals("+")&&!token.equals("-")&&!token.equals("*")&&!token.equals("/")){
            stack.push(token);
            }else{
                if(token.equals("+")){
                    int v1 = Integer.parseInt(stack.pop());
                    int v2 = Integer.parseInt(stack.pop());
                    int result = v1+v2;
                    stack.push(Integer.toString(result));
                }
                if(token.equals("*")){
                    int v1 = Integer.parseInt(stack.pop());
                    int v2 = Integer.parseInt(stack.pop());
                    int result = v1*v2;
                    stack.push(Integer.toString(result));
                }
                if(token.equals("/")){
                    int v1 = Integer.parseInt(stack.pop());
                    int v2 = Integer.parseInt(stack.pop());
                    int result = v2/v1;
                    stack.push(Integer.toString(result));
                }
                if(token.equals("-")){
                    int v1 = Integer.parseInt(stack.pop());
                    int v2 = Integer.parseInt(stack.pop());
                    int result = v2-v1;
                    stack.push(Integer.toString(result));
                }
                
            }
    
        }
        int ans = Integer.parseInt(stack.peek());
        return ans;
      }  
    }

