public class recurse{
    static int factorial(int n){
        if(n==0 || n==1){
            return 1;
        }
        return n*factorial(n-1);
    }

    public static void main(String[] args){
        int num=21;
        int result=factorial(num);
        System.out.println(result);
    }
}