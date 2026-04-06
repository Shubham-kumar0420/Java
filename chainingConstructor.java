public class chainingConstructor {
    public static void main(String[] args) {
        Student s1=new Student();
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollno);
        System.out.println(s1.school);

        System.out.println();

        Student s2=new Student("Shubham",23,102,"RKP Vidyalaya");
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.rollno);
        System.out.println(s2.school);
        System.out.println();
        Student s3=new Student("Shivangi");
        System.out.println(s3.name);
        System.out.println(s3.age);
        System.out.println(s3.rollno);
        System.out.println(s3.school);

        System.out.println();
        Student s4=new Student("Shivangi",25);
        System.out.println(s4.name);
        System.out.println(s4.age);
        System.out.println(s4.rollno);
        System.out.println(s4.school);

        System.out.println();
        Student s5=new Student("Shivangi",25,105);
        System.out.println(s5.name);
        System.out.println(s5.age);
        System.out.println(s5.rollno);
        System.out.println(s5.school);
    }
}
class Student{
    String name;
    int age;
    int rollno;
    String school;

    //default constructor
    Student(){
        // this.name="unknown";
        // this.age=0;
        // this.rollno=0;
        // this.school="unknown";  

        this("unknown",0,0,"unknown");
    }

    //parametrised constructor
    Student(String name){
        //this.name=name;

        this("name",0,0,"unknown");
    }

    Student(String name,int age){
        // this.name=name;
        // this.age=age;

        this(name,age,0,"unknown");
    }

    Student(String name,int age,int rollno){
        // this.name=name;
        // this.age=age;
        // this.rollno=rollno;

        this(name,age,rollno,"unknown");
    }

    Student(String name,int age,int rollno,String school){
        this.name=name;
        this.age=age;
        this.rollno=rollno;
        this.school=school;
    }
}
