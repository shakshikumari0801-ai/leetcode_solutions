class Solution {
    public boolean completePrime(int num) {

        // for single digit
        if(num < 10){
           return isprime(num);
        }

        int temp = num ;

        // for prefix
        while(temp > 0){
            if(!isprime(temp)){
                return false;
            }
            temp = temp/10;
        }

        int divisor = 1;
        while(divisor <= num){
            int suffix = num % (divisor * 10);

            if(!isprime(suffix)){
                return false;
            }
            divisor *= 10;
        }
        return true;
    }

    public boolean isprime(int n){

        if(n < 2) return false;

        for(int i = 2 ; i*i <= n ; i++){
            if(n%i == 0) return false;
        }
        return true;
    }
}