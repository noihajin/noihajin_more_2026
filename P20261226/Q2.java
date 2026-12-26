import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
//        I 맨 앞 문자가 알파벳 대문자인 경우 프리미엄회원
//        II 나이가 60세 이상인 경우 시니어 회원
//        III 맨 앞 문자가 소문자이고, 20살 이상, 맨 뒤의 숫자 값이 짝수인경우 준회원
//        IV 맨 앞 문자가 소문자인 경우 일반회원
//        V I~IV의 조건을 만족하는 회원이지만 나이가 20살 이하의 경우는 할인대상이 아님
//        VI 할인율은 프리미엄, 시니어, 준회원 일반회원 순으로 25 20 5 10퍼센트이다

        // 입력받기
        Scanner sc = new Scanner(System.in);

        System.out.println("회원번호>");
        // 회원번호 입력
        String num = sc.nextLine();


        // 나이를 입력
        System.out.println("나이>");
        int age = sc.nextInt();

        // 문자 비교 대문자
        if (num.equals("A")){
            System.out.println("프리미엄 회원입니다.");

        } else if (age <= 60){ // 나이가 60세 이상조건
            System.out.println("시니어 회원");
        } else if (num.equals("a") && num.equals("2")) {
            System.out.println("준회원");
        } else if (num.equals("a")) {
            System.out.println("일반회원");
        } else if (age >= 20) {
            
        }


    }
}
