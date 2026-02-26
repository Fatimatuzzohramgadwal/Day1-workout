class Student{
    Student(){
        System.out.println("constructor");
    }
    Student(int a){
        System.out.println("value is 1.34");
    }
    Student(int a,int b){
        System.out.println("value is 10,20");
    }
}
class Constructor {
    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student(1);
        Student s3=new Student(10,20);
    }
}