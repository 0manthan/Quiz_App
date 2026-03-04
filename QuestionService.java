import java.util.Scanner;

public class QuestionService
{
    Question[]  questions=new Question[5];
    String[] selection=new String[5];
    public QuestionService()
    {
        questions[0]=new Question(1,"size of int","2","4","6","8","4");
        questions[1]=new Question(2,"size of double","2","4","6","8","8");
        questions[2]=new Question(3,"size of char","2","4","6","8","2");
        questions[3]=new Question(4,"size of long","2","4","6","8","8");
        questions[4]=new Question(5,"size of boolean","2","4","1","8","1");
    }
    public void playQuiz()
    {
        int i=0;
        for(Question question:questions)
        {
            System.out.println("Question no.: "+question.getId());
            System.out.println(question.getQuestion());
            System.out.println(question.getOption1());
            System.out.println(question.getOption2());
            System.out.println(question.getOption3());
            System.out.println(question.getOption4());

            Scanner sc=new Scanner(System.in);
            selection[i]  = sc.nextLine();
            i++;
        }
//        for (String selection:selection)
//        {
//            System.out.println(selection);
//        }
    }
    public void printScores()
    {
        int score=0;
        for(int j=0;j<questions.length;j++)
        {
            Question question=questions[j];
            String actualAnswer=question.getAnswer();
            String userAnswer=selection[j];
            if(actualAnswer.equals(userAnswer))
            {
                score++;
            }
        }
        System.out.println("Your Score is:"+score);
    }
}
