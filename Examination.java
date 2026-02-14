
import java.util.Scanner;

class TestEvaluation
{
    char[] correctAnswers;
    char[] studentAnswers;
    int no_of_questions;

    int marks;
    int unansweredCount;
    int correctCount;
    int wrongCount;
    String status;

    TestEvaluation(char [] correctAnswers, char [] studentAnswers, int no_of_questions)
    {
        this.correctAnswers = correctAnswers;
        this.studentAnswers = studentAnswers;
        this.no_of_questions = no_of_questions;

        unansweredCount = 0;
        correctCount = 0;
        wrongCount = 0;
    }

    int evaluate()
    {
        marks = 0;

        System.out.println("Question\tSubmitted Answer\tcorrect Answer\tResult");

        for (int i = 0; i < no_of_questions; i++)
        {
            if (studentAnswers[i] == 'x')
            {
                marks += 0;
                unansweredCount++;
                status = "UNANSWERED";
            }
            else if (studentAnswers[i] == correctAnswers[i])
            {
                marks += 1;
                correctCount++;
                status = "CORRECT";
            }
            else
            {
                marks -= 0;
                wrongCount++;
                status = "WRONG";
            }

            System.out.println("\t" + (i+1) + "\t\t" + studentAnswers[i] + "\t\t" + correctAnswers[i] + "\t\t" + status);

        }

        System.out.println("\n");

        return marks;
        
    }

    void viewDetails()
    {
        if (marks >= 5)
        {
            System.out.println("Status : Student has passed the examination!");
        }
        else
        {
            System.out.println("Status : Student has failed the examination.");
        }

        System.out.println("\nMarks Student scored: " + marks);
        System.out.println("No of questions unanswered: " + unansweredCount);
        System.out.println("No of questions correct: " + correctCount);
        System.out.println("No of questions wrong: " + wrongCount +"\n");
    }

}

class Examination
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter correct answers for 8 questions (a, b, c, d):");
        String correctAns = scanner.nextLine();
        char q1[] = new char[8];
        for (int i = 0; i < 8; i++)
        {
            q1[i] = correctAns.charAt(i);
        }

        System.out.println("Enter student's answers for 8 questions (a, b, c, d, x):");
        String studentAns = scanner.nextLine();
        char q2[] = new char[8];
        for (int i = 0; i < 8; i++)
        {
            q2[i] = studentAns.charAt(i);
        }
         

        TestEvaluation student1 = new TestEvaluation(q1, q2, 8);
        int std1Marks = student1.evaluate();
        student1.viewDetails();

    }
}