package quizProject;
import java.util.*;

public class quiz {
	
	public static void main (String [] args) {		
		Scanner sc = new Scanner(System.in);
		
		ArrayList <Question> questions = new ArrayList<>();
		questions.add(new Question("What is 2+2?\n","4","7","2","3"));
		questions.add(new Question("What is 2+3?\n","5","3","6","4"));
		questions.add(new Question("What is 2+4?\n","6","8","9","7"));
		questions.add(new Question("What is 2+5?\n","7","6","5","9"));

		QuizGame game = new QuizGame(questions);
		
		System.out.println("Choose the correct answer: \n");
		
		for(int i =0; i <questions.size();i++) {
			Question q = questions.get(i);
			System.out.println(q.getQuestion());
			
			for(String s : game.shuffleOptions(q))System.out.println(s);
			
			String answer = sc.nextLine();
			if(game.checkAnswer(q, answer))System.out.println("Well done! Answer is correct!\n");
			else System.out.println("Incorrect. Correct answer is "+questions.get(i).getAnswer() + "\n");
		}
		
		
		
		
				}
	
	

}
