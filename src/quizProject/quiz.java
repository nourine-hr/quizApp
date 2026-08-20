package quizProject;
import java.util.*;

public class quiz {
	
	public static void main (String [] args) {		
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		
		ArrayList <Question> questions = new ArrayList<>();
		questions.add(new Question("What is 2+2?\n","4","7","2","3"));
		questions.add(new Question("What is 2+3?\n","5","3","6","4"));
		questions.add(new Question("What is 2+4?\n","6","8","9","7"));
		questions.add(new Question("What is 2+5?\n","7","6","5","9"));

		System.out.println("Choose the correct answer: \n");
		
		for(int i =0; i <questions.size();i++) {
			int r = random.nextInt(1,4);
			Question q = questions.get(i);
			System.out.println(q.getQuestion());
			
			System.out.println(q.options.get(r));
			System.out.println(q.options.get((r+1)%4));
			System.out.println(q.options.get((r+2)%4));
			System.out.println(q.options.get((r+3)%4));

			
			String answer = sc.nextLine();
			if(answer.equals(questions.get(i).getAnswer()))System.out.println("Well done! Answer is correct!");
			else System.out.println("Incorrect. Correct answer is "+questions.get(i).getAnswer() );
		}
		
		
		
		
				}
	
	

}
