import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("割られる数を入力してください:");
    int numerator = scanner.nextInt();

    System.out.print("割る数を入力してください:");
    int denominator = scanner.nextInt();

    // セロで割ることを許容して、エラーを意図的に発生させる
    int result = numerator / denominator;

    // 結果を表示
    System.out.println("結果: " + result);
    
    scanner.close();
  }
}