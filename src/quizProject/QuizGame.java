package quizProject;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class QuizGame {
	Scanner sc = new Scanner(System.in);
	Random random = new Random();
	
	ArrayList <Question> questions ;
	
	public QuizGame(ArrayList<Question> questions) {
        this.questions = questions;
    }
	
	public ArrayList<String> shuffleOptions(Question q) {
		ArrayList <String> shuffled = new ArrayList<>();
			int r = random.nextInt(1,4);
			
			shuffled.add(q.options.get(r));
			shuffled.add(q.options.get((r+1)%4));
			shuffled.add(q.options.get((r+2)%4));
			shuffled.add(q.options.get((r+3)%4));
			return shuffled;
	}	
	
	public boolean checkAnswer(Question q, String answer) {
		return answer.equals(q.getAnswer());
	}
	 public ArrayList<Question> getQuestions() {
	        return questions;
	    }
	
		
		
	

}
