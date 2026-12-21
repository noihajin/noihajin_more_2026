import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        // 숫자 입력받기
        System.out.println("첫번째 숫자를 입력하세요: ");
        Scanner sc = new Scanner(System.in);
        byte a = sc.nextByte();

        // 두번째 숫자 입력받기
        System.out.println("두번째 숫자를 입력하세요: ");
        Scanner sc1 = new Scanner(System.in);
        int b = sc1.nextInt();



        // 입력한 숫자를 곱하기
        System.out.println(" 당신이 입력한 숫자는 " + a   +"와" + b + "이고 둘의 합은 " + (a+b) );
        // 연속해서 출력하기
        System.out.println(" 실수했군요 당신이 입력한 숫자는 " + a   +"와" + b + "이고 둘의 합은 " + a +b );


        sc.close();





        //
    }
}
