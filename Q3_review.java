import java.util.Scanner;

public class Q3_review {
    public static void main(String[] args) {
        // 문자 입력받기
        Scanner sc = new Scanner(System.in);

        System.out.println("첫번째 문자를 입력하세요: ");

        // 문자 타입 변수 선언
        char a = sc.next().charAt(0);


        // Q. charAt(0)인 이유
        // A. 자바의 Scanner 클래스에는 nextInt(), nextDouble(), next()(문자열)는 있지만
        // nextChar() 메서드는 존재하지 않습니다.
        // 따라서 sc.next()로 먼저 문자열(String)을 입력받은 뒤,
        // 그 문자열의 가장 첫 번째 글자(인덱스 0)만 꺼내어 char 타입에 담기 위해 .charAt(0)을 사용합니다.


        // 두번째 문자 입력받기
        System.out.println("두번째 문자를 입력하세요: ");
        char b = sc.next().charAt(0);

        // 입력받은 문자열 2개의 사이에 존재하는 알파벳 개수 찾는 로직
        // 1. 문자를 아스키 코드로 변환 = 문자 타입을 정수형으로 변환
        int c = (int)a;
        int d = (int)b;

        // 2. 정수형으로 변환된 문자 타입의 차을 구하기
        System.out.println( "입력한 숫자는 " + a + "와 " + b + "이고 둘 사이에 존재하는 알파벳 개수는 " + (d-c-1) + "입니다. " );

        sc.close();

    }
}
