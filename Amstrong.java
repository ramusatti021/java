import java.util.Scanner;
class Amstrong{
    public static void main(String[] args){
        int number,originalnumber,remainder;
        int result=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr a number:");
        number=sc.nextInt();
        originalnumber=number;
        while(originalnumber !=0){
            remainder=originalnumber%10;
            result=result+(remainder*remainder*remainder);
            originalnumber=originalnumber/10;
        }
        if(result==number){
            System.out.println(number+" is a Armstrong");
        }
        else{
            System.out.println(number+" is NOT an Armstrong");
        }
    }
}

