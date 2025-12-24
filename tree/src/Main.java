import java.util.Random;

public class Main {
    public static final String Reset = "\u001B[0m";
    public static final String Green = "\u001B[32m";
    public static final String Red = "\u001B[31m";
    public static final String Yellow = "\u001B[33m";
    public static final String Blue = "\u001B[34m"; // 34가 표준 파란색
    public static final String clear = "\033[H\033[2J"; // \033이 올바른 시작 코드

    public static void main(String[] args) throws InterruptedException {
        int height = 10;
        Random ran = new Random();

        while (true) {
            // 화면 지우기
            System.out.print(clear);
            System.out.flush();

            // 잎 부분
            for (int i = 0; i < height; i++) {
                // 왼쪽 공백 출력
                for (int j = 0; j < height - i - 1; j++) {
                    System.out.print(" ");
                }

                //장식
                for (int k = 0; k < (2 * i + 1); k++) {
                    if (i == 0) {
                        System.out.print(Yellow + "@" + Reset); // 꼭대기 별
                    } else {
                        int rand = ran.nextInt(10);
                        if (rand < 2) {
                            System.out.print(Red + "o" + Reset);
                        } else if (rand < 4) {
                            System.out.print(Blue + "&" + Reset);
                        } else if (rand < 5) {
                            System.out.print(Yellow + "+" + Reset);
                        } else {
                            System.out.print(Green + "*" + Reset);
                        }
                    }
                }
                System.out.println();
            }

            // 나무 기둥 부분
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < height - 2; j++) {
                    System.out.print(" ");
                }
                System.out.println(Yellow + "||||" + Reset);
            }

            //딜레이
            Thread.sleep(500);
        }
    }
}