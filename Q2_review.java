import java.util.Scanner;

public class Q2_review {
    public static void main(String[] args) {
        // 숫자 입력받기
        System.out.println("첫번째 숫자를 입력하세요: ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        // 두번째 숫자 입력받기
        System.out.println("두번째 숫자를 입력하세요: ");
        int b = sc.nextInt();

        // int를 더 작은 byte 로 강제 형변환
        // Q. 오ㅐ?
        // A. int(4바이트)보다 작은 정수 타입(byte, short, char)은 사칙연산(+, -, *, /)을 수행할 때
        // 자동으로 int 타입으로 변환된 뒤 계산

        // Q. byte c = (byte) a + b; 가 안되는 이유
        // A. byte로 바뀐 a와 int인 b를 더한다
        // 이때 자바 규칙에 의해 byte가 다시 int로 자동 변환되어 int + int 덧셈이 일어난다
        byte c = (byte) (a + b);

        // 입력한 숫자를 곱하기
        System.out.println(" 당신이 입력한 숫자는 " + a   +"와 " + b + "이고 둘의 합은 " + c );
        // 연속해서 출력하기
        System.out.println(" 실수했군요 당신이 입력한 숫자는 " + a   +"와 " + b + "이고 둘의 합은 " + a +b );


        sc.close();





        //
    }
}
