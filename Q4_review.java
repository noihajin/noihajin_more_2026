import java.util.Scanner;

public class Q4_review {
    public static void main(String[] args) {
        // 문자 하나 숫자 하나를 입력 받아, 입력한 문자로부터 숫자만큼 떨어져 있는 알파벳
        // 을 리턴 하려는 알고리즘


        // 문자 입력받기
        Scanner sc = new Scanner(System.in);
        System.out.println("첫번째 문자를 입력하세요: ");

        char a = sc.next().charAt(0);

        // 두번째 숫자 입력받기
        System.out.println("두번째 숫자를 입력하세요: ");

        int b = sc.nextInt();


        // a와 b의합을 c라는 변수에 넣기, 여기서 char타입의 a는 자동으로 형변환되어 int로 변환된다.
        int c = a + b;

        // 정수형으로 계산된 c를 char로 강제 형변환
        char d = (char) c;

        // 결과 출력
        System.out.println( "입력한 숫자는 " + a + "와 " + b + "이고 " + a + "로 부터 "  + b + "번째 알파벳은 "
        + d + "입니다.");



    }
}
