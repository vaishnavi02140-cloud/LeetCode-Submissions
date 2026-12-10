class Solution {
    public static int addDigits(int num) {
        int sum = 0;
        while(num != 0){
            int lastD = num%10;
            sum += lastD;
            num = num/10;
        }
        if(sum < 10){
            return sum;
        } else{
            return addDigits(sum);
        }
        
    }
}