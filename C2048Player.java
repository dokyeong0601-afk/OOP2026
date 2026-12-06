import java.util.Scanner;

public class C2048Player {
    public static void main(String[] args) {
        // 게임 객체 생성 및 초기 보드 출력
        C2048 obj = new C2048();
        System.out.println("==== 2048 게임 시작 ====");
        obj.display();

        Scanner scanner = new Scanner(System.in);
        int key = -1;

        // 0을 입력하거나 게임오버가 될 때까지 반복
        while (key != 0) {
            System.out.print("방향을 입력하세요 (1:왼쪽, 2:오른쪽, 3:위, 4:아래, 0:종료): ");

            // 숫자가 입력되었는지 확인하여 오류 방지
            if (scanner.hasNextInt()) {
                key = scanner.nextInt();

                if (key == 1) {
                    obj.left();
                } else if (key == 2) {
                    obj.right();
                } else if (key == 3) {
                    obj.up();
                } else if (key == 4) {
                    obj.down();
                } else if (key == 0) {
                    System.out.println("게임을 종료합니다. 최종 점수: " + obj.score);
                } else {
                    System.out.println("잘못된 입력입니다. 0~4 사이의 숫자를 입력해주세요.");
                }

                // 이동 후 게임오버 판정
                if (key >= 1 && key <= 4 && obj.isGameOver()) {
                    System.out.println("==== 게임 오버! 최종 점수: " + obj.score + " ====");
                    break;
                }
            } else {
                // 숫자가 아닌 문자(예: 알파벳)가 들어왔을 때 무시
                System.out.println("잘못된 입력입니다. 숫자로 입력해주세요.");
                scanner.next(); // 버퍼 비우기
            }
        }

        scanner.close();
    }
}