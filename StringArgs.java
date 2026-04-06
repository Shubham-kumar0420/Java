public class StringArgs {
    public static void main(String[] args) {
        System.out.println("Number of Arguments"+args.length);

        for(int i=0;i<args.length;i++){
            System.out.println("Arguments "+i+"="+args[i]);
        }
    }
}
