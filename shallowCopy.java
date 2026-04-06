

public class shallowCopy {
    public static void main(String[] args) {
        Random r1=new Random(3, 6);
        Random r2=new Random(r1);//deep copy
        r2.x=4;
        r2.y=6;
        System.out.println(r2.x+","+r2.y);
        System.out.println(r1.x+","+r1.y);
        Random r3=r1;
        r3.x=1;
        r3.y=2;
        System.out.println(r3.x+","+r3.y);//shallow copy
        System.out.println(r1.x+","+r1.y);
    }
}
class Random{
    int x;
    int y;

    Random(int x,int y){
        this.x=x;
        this.y=y;
    }

    Random (Random r){
        this.x=r.x;
        this.y=r.y;
    }
}