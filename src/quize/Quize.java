package quize;
import java.util.ArrayList;
import  java.util.Collections;
import  java.util.Arrays;
import  java.util.List;
import java.util.Scanner;

public class Quize {
    public static void main(String[] args) {

        //問題を配列でまとめる
        Question[] questions = {
                new Question("猫キャラの名前は？1.ポシェットの鎧さん 2.シーサーさん 3.ハチワレ：", 3),
                new Question("怖いもの知らずなキャラは？ 1.うさぎ 2.ちいかわ 3.モモンガ：", 1),
                new Question("皆に尊敬されてる強いキャラは？ 1.くりまんじゅう 2.ラッコ 3.ラーメンの鎧さん：",2),
                new Question("アイドルグループの名前は？ 1.パジャマパーティーズ 2.ふわふわガールズ 3.タコ焼きシスターズ：", 1),
                new Question("むちゃうマンの中のキャラは？ 1.ラーメンの鎧さん 2.ポシェットの鎧さん 3.労働の鎧さん：", 3),
                new Question("うさぎは草むしり検定何級？ 1.1級 2.2級 3.3級 4.4級 5.5級：",3),
                new Question("ハチワレが歌ってるed曲は何？ 1.蛍の光 2.ひとりごつ 3.青雲 4.ビリーブ：",2)
        };
        //リスト化してシャッフル
        List<Question> questionList = new ArrayList<>(Arrays.asList(questions));
        Collections.shuffle(questionList);

        Scanner scanner = new Scanner(System.in);
        int score = 0;

        //ループで問題を出す
        for (int i = 0; i < questionList.size(); i++) {
            System.out.println("第" + (i + 1) + "問");
            System.out.println(questionList.get(i).text);

            int answer = scanner.nextInt();

            if (answer == questionList.get(i).correctAnswer) {
                System.out.println("正解🌞\n");
                score++;
            } else {
                System.out.println("不正解…正解は" + questionList.get(i).correctAnswer + "です😺");
            }
        }

        System.out.println("あなたのスコアは：" + score + "/" + questionList.size());

        if (score == questionList.size()) {
            System.out.println( "すごい！ちいかわオタクの鏡だ🎯お祝いに郎のラーメン食べに行こう🍜");
        } else if (score >= 4) {
            System.out.println("良い感じ！ウラ！ヤハ🌱");
        } else if (score >= 2){
            System.out.println("もっと上を目指せる✨");
        } else {
            System.out.println("次はファイト🚩");
        }
    }
}