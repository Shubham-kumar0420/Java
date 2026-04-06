public class Static01 {
    public static void main(String[] args) {
        Student s1=new Student("Shivangi",25,101);
        Student s2=new Student("Manish",26,102);
        //Student.school="RKPV";
        System.out.println(s1.name+","+s1.age+","+s1.rno+","+Student.school);
        System.out.println(s2.name+","+s2.age+","+s2.rno+","+Student.school);
        //s1.school=Student.school
        
    }
}
class Student{
    String name;
    int age;
    int rno;
    static String school;

    Student(String name,int age,int rno){
        this.name=name;
        this.age=age;
        this.rno=rno;
    }
    static{//it is used to initialize static variable
        school="RKPV";
    }
}
