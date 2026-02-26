import java.util.Scanner;
//perfect number//
public class basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int sum=0;
        for(int i=1;i<num;i++){
            if(num%i==0){
                System.out.print(i+",");
                sum+=i;
            }
        }System.out.println(" are the divisors of "+num);
        if(sum==num){
            System.out.println(num+" is a perfect number");
        }else{
            System.out.println(num+" is not a perfect number");
        }
    }
}