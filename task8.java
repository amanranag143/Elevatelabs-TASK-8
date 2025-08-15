package javadeveloper_internship;
import java.util.*;

class Question {
    String questionText;
    String[] options;
    char correctOption;

    public Question(String questionText, String[] options, char correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }
}

public class task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Question> quiz = new ArrayList<>();
        quiz.add(new Question("Which planet is known as the Red Planet?",
                new String[]{"A. Earth", "B. Mars", "C. Jupiter", "D. Venus"}, 'B'));
        quiz.add(new Question("Who developed Java programming language?",
                new String[]{"A. James Gosling", "B. Dennis Ritchie", "C. Bjarne Stroustrup", "D. Guido van Rossum"}, 'A'));
        quiz.add(new Question("What is the capital of France?",
                new String[]{"A. Rome", "B. Paris", "C. Madrid", "D. Berlin"}, 'B'));

        int score = 0;
        System.out.println("===== Welcome to the Online Quiz =====\n");

        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);
            System.out.println((i + 1) + ". " + q.questionText);
            for (String option : q.options) {
                System.out.println(option);
            }

            char answer;
            while (true) {
                System.out.print("Your answer (A/B/C/D): ");
                String input = sc.next().trim().toUpperCase();
                if (input.length() == 1 && "ABCD".contains(input)) {
                    answer = input.charAt(0);
                    break;
                } else {
                    System.out.println("⚠ Invalid choice. Please enter A, B, C, or D.");
                }
            }

            if (answer == q.correctOption) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is: " + q.correctOption + "\n");
            }
        }

        System.out.println("===== Quiz Finished! =====");
        System.out.println("Your Score: " + score + "/" + quiz.size());

        if (score == quiz.size()) {
            System.out.println("🎉 Excellent! Perfect Score!");
        } else if (score >= quiz.size() / 2) {
            System.out.println("👍 Good job! You passed!");
        } else {
            System.out.println("😢 Better luck next time!");
        }

        sc.close();
    }
}
