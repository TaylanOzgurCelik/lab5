import java.util.ArrayList;

public class Lab5_bonus{

    public static ArrayList<Integer> fibList = null;    

    public static void main(String[] ar){



    System.out.println(fib(5));
    System.out.println(fibList);
    System.out.println(fib(10));
    System.out.println(fibList);

    }
    // 0,1,1,2,3,5,8,13...
    // 0 1 2 3 4 5 6 7
    public static int fib(int n){
        
        if (fibList==null) {
            fibList= new ArrayList<Integer>();
            fibList.add(0);
            fibList.add(1);

        }
        if (n >= fibList.size()) {
            
            Integer a = fib(n-1)+fib(n-2);
            fibList.add(a);
            return a;

        }else{
            return fibList.get(n); 
        }
    

        //return fib(n-1)+fib(n-2);
        
    }
        
        



}

