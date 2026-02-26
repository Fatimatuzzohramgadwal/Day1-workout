class Grade {
   public static void main(String[] args){
    int a=74;
    if(a>=90){
        System.out.println("grade is A");
    }
    else if(a>=75 && a<=89){
        System.out.println("grade is B");
    }
    else if(a>=50 && a<=74){
        System.out.println("grade is C");
    }
    else{
        System.out.println("grade is fail");
    }
   } 
}