class Sumofdigit {
    public static void main(String[] args){
        int n=123;
        int sum=0;
        int temp=Math.abs(n);
        while(temp>0){
            int lastDigit=temp%10;
            sum+=lastDigit;
            temp=temp/10;
        }
        System.out.println("Input:"+n);
        System.out.println("Output"+sum);
    }    
}
