import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("브런치명을 선택하세요: (1:add 2:commit 3:push 4:create pull  5:)");

        // System.out.println("커밋모드를 선택하세요: (1:add 2:commit 3:push 4:create pull  5:)");

        String str = sc.nextLine();

        // 반복문 시작
        if (str.equals("git add exercise.java")){
            System.out.println("커밋모드를 선택하세요: (1:add 2:commit 3:push 4:create pull  5:)");
        } else if (str.equals("git commit -m java test example")) {
            System.out.println("commit 모드를 입력해주세요:");
        } else if (str.equals("git push origin common")) {
            System.out.println("commit 모드를 입력해주세요:");
        } else if (str.equals("git pull request origin common")) {
            System.out.println("브런치명을 선택하세요:");
        } else if(str.equals("error")){
            System.out.println("프로그램을 종료합니다. ");
        }

        sc.close();
    }
}
