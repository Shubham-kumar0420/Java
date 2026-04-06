public class staticAndFinal {
    public static void main(String[] args) {
        Student s1=new Student("Manish",23,101,"RKPV");
        System.out.println(s1.name+","+s1.age+","+s1.rno+","+s1.school);
    }
}
class Student{
    String name;
    int age;
    int rno;
    String school;
    //static String school; class variable

    Student(String name,int age,int rno,String school){
        this.name=name;
        this.age=age;
        this.rno=rno;
        this.school=school;
    }
}
