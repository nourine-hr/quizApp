package quizProject;

import java.util.ArrayList;

public class Question {
	public static ArrayList<String> questions = new ArrayList<>();
	public static ArrayList <String> answers =new ArrayList<>();
	public ArrayList <String> options = new ArrayList<>();
	public int id;
	
	public Question (String question, String answer,String inc1,String inc2, String inc3) {
		questions.add(question);
		answers.add(answer);
		options.add(answer);
		options.add(inc1);
		options.add(inc2);
		options.add(inc3);

		this.id = questions.size()-1;
	}
	
	public String getQuestion() {
		return questions.get(id);
	}
	public String getAnswer() {
		return answers.get(id);
	}
	
}
