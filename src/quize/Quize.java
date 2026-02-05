package quize;

import java.util.Scanner;

public class Quize {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        //問題を配列でまとめる
        Question[] questions = {
                new Question("猫キャラの名前は？1.ポシェットの鎧さん 2.シーサーさん 3.ハチワレ", 3),
                new Question("怖いもの知らずなキャラは？ 1.うさぎ 2.ちいかわ 3.モモンガ", 1),
                new Question("皆に尊敬されてる強いキャラは？ 1.栗まんじゅう 2.ラッコ 3.ラーメンの鎧さん",2),
                new Question("アイドルグループの名前は？ 1.パジャマパーティーズ 2.ふわふわガールズ 3.タコ焼きシスターズ", 1),
                new Question("むちゃうマンの中のキャラは？ 1.ラーメンの鎧さん 2.ポシェットの鎧さん 3.労働の鎧さん", 3),
                new Question("うさぎは草むしり検定何級？ 1.1級 2.2級 3.3級 4.4級 5.5級",3),
                new Question("ハチワレが歌ってるed曲は何？ 1.蛍の光 2.ひとりごつ 3.青雲 4.ビリーブ",2)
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

        System.out.println("あなたのスコアは：" + score + "/" + questions.length);

        if (score == questions.length) {
            System.out.println( "天才だね🎯");
        } else if (score >= 4) {
            System.out.println("良い感じ🌱");
        } else if (score >= 2){
            System.out.println("もっと上を目指せる✨");
        } else {
            System.out.println("次はファイト🚩");
        }
    }
}