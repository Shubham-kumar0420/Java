public class Class {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="Shubham";
        s1.age=23;
        s1.Rollno=106;
        s1.school="RKP Vidyalaya";
        s1.markAttandance();
        s1.details();

        Student s2=new Student();
        s2.name="Manish";
        s2.age=24;
        s2.Rollno=105;
        s2.school="RKP Vidyalaya";
        s2.markAttandance();
        s2.details();
    }
    
}
class Student{
    String name;
    int age;
    int Rollno;
    String school;

    void markAttandance(){
        System.out.println("Attandance markrd by "+name);
    }
    void details(){
        System.out.println(name+","+age+","+Rollno+","+school);
    }
}
