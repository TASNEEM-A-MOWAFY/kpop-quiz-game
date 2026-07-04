
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        String [] questions = {"Who sang 'OMG'?",
                               "Who sang 'Rover'?",
                               "Who Sang 'Igloo'?",
                               "Who sang 'Love hangover'?"};


        String [][] choices = {{"1.Twice","2.New Jeans","3.Baby Monster","4.ILLIT"},
                               {"1.Kai","2.Felix","3.Taemin","4.Jungkook"},
                               {"1.BlackPink","2.Exo","3.RedVelvet","4.Kiss Of Life"},
                               {"1.Lisa","2.Jisso","3.Jennie","4.Rose"}};

        int [] answers = {2,1,4,3};
        int score = 0;
        int guess;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("*************************");
        System.out.println("Welcome to the Quiz Game");
        System.out.println("*************************");
        System.out.println("Please answer the following questions");
        System.out.println("*************************");

        for (int i = 0; i < questions.length; i++){
            System.out.println(questions[i]);
            for(String choice : choices[i]){
                System.out.println(choice);
              
            }  
            System.err.print("Please enter the number of your answer: ");
            guess = sc.nextInt();
            
            if (guess == answers[i]){
            System.out.println("Correct!");
            score++;
        }
        else{
            System.out.println("Wrong!");
        }
        System.out.println(" ");
      }
        System.out.println("*************************");
        System.out.println("Your score is: " + score + " out of " + questions.length);
        System.out.println("*************************");
    }
    
}

