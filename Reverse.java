class Reverse {
    public static void main(String[] args){
        int num = 1234;
        int rev = 0;
        System.out.println("original: " +num);
        while(num!=0){
            rev=rev*10+(num%10);
            num /= 10;
        }
        System.out.println("reverse is: " +rev);
    }    
}
