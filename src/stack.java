public class stack {
    int[] arr ;
    int size ;

    stack(){
        this.arr = new int[1000];
        this.size = 0;
    }

    void push(int val){
        this.arr[this.size] = val;
        this.size++;
    }

    int pop(){
        if(this.size == 0) {
            return -1;
        }
        int num = this.arr[this.size - 1];
        this.size--;
        return num;
    }

    int peek(){
        if(this.size == 0) {
            return -1;
        }
        return this.arr[this.size - 1];
    }

}
