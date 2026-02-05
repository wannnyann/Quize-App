package quize;

import java.util.Scanner;

public class Quize {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        //問題を配列でまとめる
        Question[] questions = {
                new Question("16 + 12 =", 28),
                new Question("7 * 5 =", 35),
                new Question("80 / 3 =", 26),
                new Question("77 % 2 =",1),
                new Question("6 - 11 =",-5)
        };

        int score = 0;
        //ループで問題を出す
        for (int i = 0; i < questions.length; i++) {
            System.out.println("第" + (i + 1) + "問");
            System.out.println(questions[i].text);

        int answer = scanner.nextInt();

        if (answer == questions[i].correctAnswer) {
            System.out.println("正解🌞\n");
            score++;
        } else {
            System.out.println("不正解…正解は" + questions[i].correctAnswer + "です😺");
        }
    }
                System.out.println("あなたのスコアは：" + score +"/" + questions.length);

            }
        }

