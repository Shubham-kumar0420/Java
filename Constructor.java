public class Constructor {
    public static void main(String[] args) {
        // Student s1=new Student();
        // System.out.println(s1.name);
        // System.out.println(s1.age);
        // System.out.println(s1.rollno);
        // System.out.println(s1.school);

        Student s1=new Student("Shubham",23,101,"RKP Vidyalaya");
        
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollno);
        System.out.println(s1.school);
        
        
        Student s2=new Student();
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.rollno);
        System.out.println(s2.school);

    }
}
class Student{
    String name;
    int age;
    int rollno;
    String school;

    //default constructor
    Student(){

    }

    //parametrised constructor
    Student(String name,int age,int rollno,String school){
        this.name=name;
        this.age=age;
        this.rollno=rollno;
        this.school=school;
    }
}
