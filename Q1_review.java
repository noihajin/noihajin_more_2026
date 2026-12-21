import java.util.Scanner;

public class Q1_review {
    public static void main(String[] args) {

        // 입력하기
        System.out.print("숫자를 입력하세요: ");
        // 스캐너 변수 선언
        Scanner sc = new Scanner(System.in);

        // 입력받은 변수를 int a에 담기
        int a = sc.nextInt();

        // 타입 변환 문법
        String hex = Integer.toHexString(a);


        // 16진수로 변환하는 로직 2가지
        // 1. 포맷터 사용
        // 2. 타입변환문법 사용

        // Q. 왜 16진수로 변환하는가?
        // A. 16진수 2글자가 8비트= 1바이트 즉 8글자가 4바이트= int로 직관적으로 몇바이트를 차지하는지 계산이 가능하다

        // Q.16진수는 숫자인데 왜 int가 아니라 String으로 표현하는지?
        // A.16진수는 문자와 숫자의 조합으로 되어있는 것인데 그것을 우리가 읽을 수 있는 언어로 나타내기 위해 string 이 필요하다

        // Q. 이 로직이 어디서 활용되는지?
        // A. 1. 비밀번호 암호화(SHA-256 등) 결과 해시값 생성
        //    2. 네트워크 패킷 및 하드웨어(IoT, POS 등) 통신 로그(Hex Dump) 기록
        //    3. 웹/UI 색상 코드(RGB -> #FF0000) 변환
        //    4. 한글 깨짐(UTF-8, EUC-KR 인코딩) 바이트 분석 및 파일 시그니처(보안) 검사
        // 데이터를 사람이 읽을 수 있는 안전한 텍스트 형태로 기록하거나 전송할 때 사용


        // 입력한 변수값 a를 출력하기- 1.포맷터 사용
        System.out.printf("방법1. 당신이 입력한 숫자는 %d이고 16진수로 변환하면 " + "%x입니다.%n", a , a);

        // 입력한 변수값 a를 출력하기- 2. String. 사용
        System.out.printf("방법2. 당신이 입력한 숫자는 " + a + "이고 16진수로 변환하면 " + hex +"입니다." );

        // 스캐너 종료
        sc.close();

    }


}
