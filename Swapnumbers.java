class Swapnumbers {
    public static void main(String[] args){
        int a=5;
        int b=7;
        System.out.println("before swapping a is: " + a + "b is: " + b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("after swapping a is: " +a + "b is: " + b);
    }
}