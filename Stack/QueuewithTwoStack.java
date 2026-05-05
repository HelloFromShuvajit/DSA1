import java.util.Stack;

 class MyQueue{
        Stack<Integer> s1 =new Stack<>();
        Stack<Integer> s2 =new Stack<>();
        public void push(int n){
            s1.push(n);
        }
        public int pop(){
            while(!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            int ans= s2.pop();
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
            return ans;
        }
        public int peek(){
            while(!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            int ans= s2.peek();;
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
            return ans;
        }
        public boolean isEmpty(){
            if (s1.isEmpty()) {
                return true;
            }
            return false;
        }
    }
public class QueuewithTwoStack {
   
    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.push(1);
        queue.push(2);
        queue.push(3);

        int removedItem= queue.pop();
        System.out.println("The removed item is:"+removedItem);
        
        int frontItem= queue.peek();
        System.out.println("The front item is:"+frontItem);
        
        boolean isEmpty= queue.isEmpty();
        System.out.println("Is the queue empty?:"+isEmpty);
    }
}
