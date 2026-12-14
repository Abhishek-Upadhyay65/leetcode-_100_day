class Solution {
    public int countDigits(int num) {
      int temp=num;
      int counter=0;
      while(num!=0){
        int rem =num%10;
        num/=10;
        if(temp%rem==0){
            counter++;
        }
      }
      return counter;  
    }
}