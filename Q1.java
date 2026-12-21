import java.util.Scanner;
public class Q1 {
    public static void main(String[] args) {


        // 입력하기
        System.out.print("숫자를 입력하세요: ");
        // 스캐너 변수 선언
        Scanner sc = new Scanner(System.in);

        // 입력받은 변수를 int a에 담기
        int a = sc.nextInt();

        // 입력한 변수값 a를 16진수로 출력하기
        System.out.printf("당신이 입력한 숫자는 " + a + "이고 16진수로 변환하면 %x" + "입니다." , a);

        sc.close();


    }


}
